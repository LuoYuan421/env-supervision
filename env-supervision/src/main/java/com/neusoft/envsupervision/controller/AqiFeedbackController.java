package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.dto.AfPageRequestDto;
import com.neusoft.envsupervision.dto.FeedbackDetailDto;
import com.neusoft.envsupervision.dto.PageResponseDto;
import com.neusoft.envsupervision.entity.AqiFeedback;
import com.neusoft.envsupervision.service.IAqiFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aqiFeedback")
public class AqiFeedbackController {

    @Autowired
    private IAqiFeedbackService aqiFeedbackService;

    /**
     * 提交空气质量反馈（公众端）
     */
    @PostMapping("/saveAqiFeedback")
    public int saveAqiFeedback(@RequestBody AqiFeedback aqiFeedback) {
        return aqiFeedbackService.saveAqiFeedback(aqiFeedback);
    }

    /**
     * 根据电话ID查询历史反馈（公众端：我的反馈）
     */
    @GetMapping("/listAqiFeedbackByTelId")
    public java.util.List<AqiFeedback> listAqiFeedbackByTelId(@RequestParam String telId) {
        return aqiFeedbackService.listAqiFeedbackByTelId(telId);
    }

    /**
     * 分页条件查询所有反馈（监督员端/管理员端：反馈列表）
     */
    @PostMapping("/listAqiFeedbackPage")
    public PageResponseDto<AqiFeedback> listAqiFeedbackPage(@RequestBody AfPageRequestDto afPageRequestDto) {
        return aqiFeedbackService.listAqiFeedbackPage(afPageRequestDto);
    }

    /**
     * 根据ID获取反馈详情（含关联数据）
     */
    @GetMapping("/getAqiFeedbackById")
    public FeedbackDetailDto getAqiFeedbackById(@RequestParam Integer afId) {
        return aqiFeedbackService.getAqiFeedbackDetailById(afId);
    }

    /**
     * 指派网格员处理反馈
     */
    @PostMapping("/assignMember")
    public int assignMember(@RequestBody AqiFeedback aqiFeedback) {
        return aqiFeedbackService.assignMember(aqiFeedback.getAfId(), aqiFeedback.getMemberId());
    }

    /**
     * 更新实测数据（网格员端操作）
     */
    @PostMapping("/updateActualData")
    public int updateActualData(@RequestBody AqiFeedback aqiFeedback) {
        return aqiFeedbackService.updateActualData(aqiFeedback);
    }

    /**
     * 根据网格员ID查询其负责的反馈（网格员端：我的任务）
     */
    @GetMapping("/listByMemberId")
    public java.util.List<AqiFeedback> listByMemberId(@RequestParam Integer memberId) {
        return aqiFeedbackService.listByMemberId(memberId);
    }
}
