package com.neusoft.envsupervision.service.impl;

import com.neusoft.envsupervision.dto.AfPageRequestDto;
import com.neusoft.envsupervision.dto.FeedbackDetailDto;
import com.neusoft.envsupervision.dto.PageResponseDto;
import com.neusoft.envsupervision.entity.AqiFeedback;
import com.neusoft.envsupervision.mapper.AqiFeedbackMapper;
import com.neusoft.envsupervision.service.IAqiFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AqiFeedbackServiceImpl implements IAqiFeedbackService {

    @Autowired
    private AqiFeedbackMapper aqiFeedbackMapper;

    @Override
    public int saveAqiFeedback(AqiFeedback aqiFeedback) {
        return aqiFeedbackMapper.insert(aqiFeedback);
    }

    @Override
    public List<AqiFeedback> listAqiFeedbackByTelId(String telId) {
        return aqiFeedbackMapper.listAqiFeedbackByTelId(telId);
    }

    @Override
    public PageResponseDto<AqiFeedback> listAqiFeedbackPage(AfPageRequestDto request) {
        PageResponseDto<AqiFeedback> response = new PageResponseDto<>();

        int totalRow = aqiFeedbackMapper.getAqiFeedbackCount(request);
        response.setTotalRow(totalRow);

        if (totalRow == 0) {
            return response;
        }

        int totalPageNum;
        if (totalRow % request.getMaxPageNum() == 0) {
            totalPageNum = totalRow / request.getMaxPageNum();
        } else {
            totalPageNum = totalRow / request.getMaxPageNum() + 1;
        }
        response.setTotalPageNum(totalPageNum);

        int pageNum = request.getPageNum();
        response.setPreNum(pageNum);
        response.setNextNum(pageNum);
        if (pageNum > 1) {
            response.setPreNum(pageNum - 1);
        }
        if (pageNum < totalPageNum) {
            response.setNextNum(pageNum + 1);
        }

        request.setBeginNum((pageNum - 1) * request.getMaxPageNum());

        List<AqiFeedback> list = aqiFeedbackMapper.listAqiFeedbackPage(request);

        response.setPageNum(pageNum);
        response.setMaxPageNum(request.getMaxPageNum());
        response.setList(list);

        return response;
    }

    @Override
    public AqiFeedback getAqiFeedbackById(Integer afId) {
        return aqiFeedbackMapper.getAqiFeedbackById(afId);
    }

    @Override
    public FeedbackDetailDto getAqiFeedbackDetailById(Integer afId) {
        // 从mapper获取原始LinkedHashMap（包含扁平的后缀别名列）
        Map<String, Object> rawMap = aqiFeedbackMapper.getAqiFeedbackDetailById(afId);
        if (rawMap == null || rawMap.isEmpty()) {
            return null;
        }

        FeedbackDetailDto dto = new FeedbackDetailDto();

        // 从原始Map中提取反馈基本字段并设置到DTO
        dto.setAfId(toInt(rawMap.get("af_id")));
        dto.setTelId(toString(rawMap.get("tel_id")));
        dto.setProvinceId(toInt(rawMap.get("province_id")));
        dto.setCityId(toInt(rawMap.get("city_id")));
        dto.setAddress(toString(rawMap.get("address")));
        dto.setInformation(toString(rawMap.get("information")));
        dto.setEstimatedGrade(toInt(rawMap.get("estimated_grade")));
        dto.setAfDate(toString(rawMap.get("af_date")));
        dto.setAfTime(toString(rawMap.get("af_time")));
        dto.setState(toInt(rawMap.get("state")));
        dto.setMemberId(toInt(rawMap.get("member_id")));
        dto.setRemark(toString(rawMap.get("remark")));

        // 构造关联对象Map（以下划线前缀作为key）
        Map<String, Object> supervisor = new HashMap<>();
        supervisor.put("id", rawMap.get("_supervisor_id"));
        supervisor.put("name", rawMap.get("_supervisor_name"));
        supervisor.put("phone", rawMap.get("_supervisor_phone"));
        // 只保留非空关联
        if (supervisor.get("id") != null) {
            dto.setSupervisor(supervisor);
        }

        Map<String, Object> gridProvince = new HashMap<>();
        gridProvince.put("provinceName", rawMap.get("_province_name"));
        if (gridProvince.get("provinceName") != null) {
            dto.setGridProvince(gridProvince);
        }

        Map<String, Object> gridCity = new HashMap<>();
        gridCity.put("cityName", rawMap.get("_city_name"));
        if (gridCity.get("cityName") != null) {
            dto.setGridCity(gridCity);
        }

        Map<String, Object> aqi = new HashMap<>();
        aqi.put("chineseExplain", rawMap.get("_aqi_chinese"));
        aqi.put("aqiExplain", rawMap.get("_aqi_english"));
        if (aqi.get("chineseExplain") != null) {
            dto.setAqi(aqi);
        }

        Map<String, Object> gridMember = new HashMap<>();
        gridMember.put("memberId", rawMap.get("_member_id"));
        gridMember.put("name", rawMap.get("_member_name"));
        gridMember.put("phone", rawMap.get("_member_phone"));
        if (gridMember.get("memberId") != null) {
            dto.setGridMember(gridMember);
        }

        return dto;
    }

    @Override
    public int assignMember(Integer afId, Integer memberId) {
        return aqiFeedbackMapper.assignMember(afId, memberId, 1);
    }

    @Override
    public int updateActualData(AqiFeedback aqiFeedback) {
        // 设置状态为"已处理"，不管前端传什么值
        aqiFeedback.setState(2);
        return aqiFeedbackMapper.updateActualData(aqiFeedback);
    }

    @Override
    public List<AqiFeedback> listByMemberId(Integer memberId) {
        return aqiFeedbackMapper.listByMemberId(memberId);
    }

    // ========== 工具方法 ==========

    private Integer toInt(Object obj) {
        if (obj == null) return null;
        if (obj instanceof Number) return ((Number) obj).intValue();
        try {
            return Integer.parseInt(obj.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String toString(Object obj) {
        return obj == null ? null : obj.toString();
    }
}
