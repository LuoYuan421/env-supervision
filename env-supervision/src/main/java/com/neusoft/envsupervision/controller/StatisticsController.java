package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.StatisticsResult;
import com.neusoft.envsupervision.service.IStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private IStatisticsService statisticsService;

    @GetMapping("/countByCity")
    public List<StatisticsResult> countByCity(@RequestParam(required = false) Integer provinceId) {
        return statisticsService.countByCity(provinceId);
    }

    @GetMapping("/countByEstimatedGrade")
    public List<StatisticsResult> countByEstimatedGrade(@RequestParam(required = false) Integer provinceId) {
        return statisticsService.countByEstimatedGrade(provinceId);
    }

    @GetMapping("/countByState")
    public List<StatisticsResult> countByState(@RequestParam(required = false) Integer provinceId) {
        return statisticsService.countByState(provinceId);
    }

    @GetMapping("/countByDate")
    public List<StatisticsResult> countByDate(@RequestParam(required = false) Integer provinceId) {
        return statisticsService.countByDate(provinceId);
    }

    @GetMapping("/countByProvince")
    public List<StatisticsResult> countByProvince() {
        return statisticsService.countByProvince();
    }

    @GetMapping("/countMemberByCity")
    public List<StatisticsResult> countMemberByCity(@RequestParam(required = false) Integer provinceId) {
        return statisticsService.countMemberByCity(provinceId);
    }

    @GetMapping("/countMemberByProvince")
    public List<StatisticsResult> countMemberByProvince() {
        return statisticsService.countMemberByProvince();
    }

    @GetMapping("/totalFeedback")
    public int totalFeedback() {
        return statisticsService.totalFeedback();
    }

    @GetMapping("/totalMember")
    public int totalMember() {
        return statisticsService.totalMember();
    }

    // ====== 其它数据统计接口 ======

    @GetMapping("/getAqiCount")
    public int getAqiCount() {
        return statisticsService.getAqiCount();
    }

    @GetMapping("/getAqiGoodCount")
    public int getAqiGoodCount() {
        return statisticsService.getAqiGoodCount();
    }

    @GetMapping("/getProvinceCoverage")
    public int getProvinceCoverage() {
        return statisticsService.getProvinceCoverage();
    }

    @GetMapping("/getCityCoverage")
    public int getCityCoverage() {
        return statisticsService.getCityCoverage();
    }
}
