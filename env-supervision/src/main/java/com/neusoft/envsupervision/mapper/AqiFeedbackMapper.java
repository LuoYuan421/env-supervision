package com.neusoft.envsupervision.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.envsupervision.dto.AfPageRequestDto;
import com.neusoft.envsupervision.entity.AqiFeedback;

import java.util.List;
import java.util.Map;

public interface AqiFeedbackMapper extends BaseMapper<AqiFeedback> {

    List<AqiFeedback> listAqiFeedbackByTelId(String telId);

    int getAqiFeedbackCount(AfPageRequestDto afPageRequestDto);

    List<AqiFeedback> listAqiFeedbackPage(AfPageRequestDto afPageRequestDto);

    AqiFeedback getAqiFeedbackById(Integer afId);

    /**
     * 获取反馈详情（含关联数据）
     */
    Map<String, Object> getAqiFeedbackDetailById(Integer afId);

    /**
     * 指派网格员（更新 state 和 memberId）
     */
    int assignMember(Integer afId, Integer memberId, Integer state);

    int updateActualData(AqiFeedback aqiFeedback);

    List<AqiFeedback> listByMemberId(Integer memberId);
}
