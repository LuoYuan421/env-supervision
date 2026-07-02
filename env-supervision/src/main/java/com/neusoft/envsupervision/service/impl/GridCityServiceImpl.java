package com.neusoft.envsupervision.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.envsupervision.entity.GridCity;
import com.neusoft.envsupervision.mapper.GridCityMapper;
import com.neusoft.envsupervision.service.IGridCityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GridCityServiceImpl implements IGridCityService {

    @Autowired
    private GridCityMapper gridCityMapper;

    @Override
    public List<GridCity> listAll() {
        return gridCityMapper.selectList(null);
    }

    @Override
    public List<GridCity> listByProvinceId(Integer provinceId) {
        QueryWrapper<GridCity> qw = new QueryWrapper<>();
        qw.eq("province_id", provinceId);
        return gridCityMapper.selectList(qw);
    }
}
