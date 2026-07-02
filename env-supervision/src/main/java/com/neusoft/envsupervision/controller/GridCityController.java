package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.GridCity;
import com.neusoft.envsupervision.service.IGridCityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/gridCity")
public class GridCityController {

    @Autowired
    private IGridCityService gridCityService;

    @GetMapping("/listAll")
    public List<GridCity> listAll() {
        return gridCityService.listAll();
    }

    @GetMapping("/listByProvinceId")
    public List<GridCity> listByProvinceId(@RequestParam Integer provinceId) {
        return gridCityService.listByProvinceId(provinceId);
    }
}
