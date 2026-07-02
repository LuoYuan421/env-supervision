package com.neusoft.envsupervision.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.envsupervision.entity.Aqi;
import com.neusoft.envsupervision.mapper.AqiMapper;
import com.neusoft.envsupervision.service.IAqiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AqiServiceImpl implements IAqiService {

    @Autowired
    private AqiMapper aqiMapper;

    @Override
    public List<Aqi> listAqiAll() {
        QueryWrapper<Aqi> qw = new QueryWrapper<>();
        qw.orderByAsc("aqi_id");
        return aqiMapper.selectList(qw);
    }
}
