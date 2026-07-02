package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.Aqi;
import com.neusoft.envsupervision.service.IAqiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/aqi")
public class AqiController {

    @Autowired
    private IAqiService aqiService;

    @GetMapping("/listAqiAll")
    public List<Aqi> listAqiAll() {
        return aqiService.listAqiAll();
    }
}
