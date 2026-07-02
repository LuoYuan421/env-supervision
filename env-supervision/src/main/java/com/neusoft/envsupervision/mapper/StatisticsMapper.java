package com.neusoft.envsupervision.mapper;

import com.neusoft.envsupervision.entity.StatisticsResult;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StatisticsMapper {

    /**
     * 统计各城市反馈数量
     */
    List<StatisticsResult> countByCity(@Param("provinceId") Integer provinceId);

    /**
     * 统计各预估等级的反馈数量
     */
    List<StatisticsResult> countByEstimatedGrade(@Param("provinceId") Integer provinceId);

    /**
     * 统计各状态的反馈数量
     */
    List<StatisticsResult> countByState(@Param("provinceId") Integer provinceId);

    /**
     * 统计每日反馈数量
     */
    List<StatisticsResult> countByDate(@Param("provinceId") Integer provinceId);

    /**
     * 统计各省份反馈数量
     */
    List<StatisticsResult> countByProvince();

    /**
     * 统计各城市的网格员数量
     */
    List<StatisticsResult> countMemberByCity(@Param("provinceId") Integer provinceId);

    /**
     * 统计各省份的网格员数量
     */
    List<StatisticsResult> countMemberByProvince();

    /**
     * 获取反馈总数
     */
    int totalFeedback();

    /**
     * 获取网格员总数
     */
    int totalMember();
}
