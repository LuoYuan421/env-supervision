package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.GridProvince;
import com.neusoft.envsupervision.service.IGridProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/gridProvince")
public class GridProvinceController {

    @Autowired
    private IGridProvinceService gridProvinceService;

    @GetMapping("/listAll")
    public List<GridProvince> listAll() {
        return gridProvinceService.listAll();
    }
}
