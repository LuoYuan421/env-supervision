package com.neusoft.envsupervision.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.envsupervision.entity.StatisticsResult;
import com.neusoft.envsupervision.mapper.GridCityMapper;
import com.neusoft.envsupervision.mapper.GridProvinceMapper;
import com.neusoft.envsupervision.mapper.StatisticsMapper;
import com.neusoft.envsupervision.service.IStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticsServiceImpl implements IStatisticsService {

    @Autowired
    private StatisticsMapper statisticsMapper;

    @Autowired
    private GridProvinceMapper gridProvinceMapper;

    @Autowired
    private GridCityMapper gridCityMapper;

    @Override
    public List<StatisticsResult> countByCity(Integer provinceId) {
        return statisticsMapper.countByCity(provinceId);
    }

    @Override
    public List<StatisticsResult> countByEstimatedGrade(Integer provinceId) {
        return statisticsMapper.countByEstimatedGrade(provinceId);
    }

    @Override
    public List<StatisticsResult> countByState(Integer provinceId) {
        return statisticsMapper.countByState(provinceId);
    }

    @Override
    public List<StatisticsResult> countByDate(Integer provinceId) {
        return statisticsMapper.countByDate(provinceId);
    }

    @Override
    public List<StatisticsResult> countByProvince() {
        return statisticsMapper.countByProvince();
    }

    @Override
    public List<StatisticsResult> countMemberByCity(Integer provinceId) {
        return statisticsMapper.countMemberByCity(provinceId);
    }

    @Override
    public List<StatisticsResult> countMemberByProvince() {
        return statisticsMapper.countMemberByProvince();
    }

    @Override
    public int totalFeedback() {
        return statisticsMapper.totalFeedback();
    }

    @Override
    public int totalMember() {
        return statisticsMapper.totalMember();
    }

    @Override
    public int getAqiCount() {
        // 反馈总数（供其它数据统计页面使用）
        return statisticsMapper.totalFeedback();
    }

    @Override
    public int getAqiGoodCount() {
        // 良好率 = 预估等级为"优"的反馈数 / 反馈总数 * 100
        int totalCount = statisticsMapper.totalFeedback();
        if (totalCount == 0) return 0;
        int goodCount = statisticsMapper.countByEstimatedGrade(null).stream()
            .filter(r -> "优".equals(r.getName()))
            .mapToInt(StatisticsResult::getValue)
            .sum();
        return goodCount * 100 / totalCount;
    }

    @Override
    public int getProvinceCoverage() {
        // 省覆盖率 = 有反馈的省份 / 总省份 * 100
        int totalWithFeedback = statisticsMapper.countByProvince().size();
        int totalProvinces = gridProvinceMapper.selectCount(new QueryWrapper<>()).intValue();
        if (totalProvinces == 0) return 0;
        return totalWithFeedback * 100 / totalProvinces;
    }

    @Override
    public int getCityCoverage() {
        // 市覆盖率 = 有反馈的城市 / 总城市 * 100
        int totalWithFeedback = statisticsMapper.countByCity(null).size();
        int totalCities = gridCityMapper.selectCount(new QueryWrapper<>()).intValue();
        if (totalCities == 0) return 0;
        return totalWithFeedback * 100 / totalCities;
    }
}
