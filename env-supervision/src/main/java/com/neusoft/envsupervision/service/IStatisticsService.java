package com.neusoft.envsupervision.service;

import com.neusoft.envsupervision.entity.StatisticsResult;
import java.util.List;

public interface IStatisticsService {

    List<StatisticsResult> countByCity(Integer provinceId);

    List<StatisticsResult> countByEstimatedGrade(Integer provinceId);

    List<StatisticsResult> countByState(Integer provinceId);

    List<StatisticsResult> countByDate(Integer provinceId);

    List<StatisticsResult> countByProvince();

    List<StatisticsResult> countMemberByCity(Integer provinceId);

    List<StatisticsResult> countMemberByProvince();

    int totalFeedback();

    int totalMember();

    int getAqiCount();

    int getAqiGoodCount();

    int getProvinceCoverage();

    int getCityCoverage();
}
