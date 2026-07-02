package com.neusoft.envsupervision.service;

import com.neusoft.envsupervision.dto.AfPageRequestDto;
import com.neusoft.envsupervision.dto.FeedbackDetailDto;
import com.neusoft.envsupervision.dto.PageResponseDto;
import com.neusoft.envsupervision.entity.AqiFeedback;

import java.util.List;
import java.util.Map;

public interface IAqiFeedbackService {

    int saveAqiFeedback(AqiFeedback aqiFeedback);

    List<AqiFeedback> listAqiFeedbackByTelId(String telId);

    PageResponseDto<AqiFeedback> listAqiFeedbackPage(AfPageRequestDto afPageRequestDto);

    AqiFeedback getAqiFeedbackById(Integer afId);

    FeedbackDetailDto getAqiFeedbackDetailById(Integer afId);

    int assignMember(Integer afId, Integer memberId);

    int updateActualData(AqiFeedback aqiFeedback);

    List<AqiFeedback> listByMemberId(Integer memberId);
}
