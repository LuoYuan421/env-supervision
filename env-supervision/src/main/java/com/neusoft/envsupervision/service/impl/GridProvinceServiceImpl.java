package com.neusoft.envsupervision.service.impl;

import com.neusoft.envsupervision.entity.GridProvince;
import com.neusoft.envsupervision.mapper.GridProvinceMapper;
import com.neusoft.envsupervision.service.IGridProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GridProvinceServiceImpl implements IGridProvinceService {

    @Autowired
    private GridProvinceMapper gridProvinceMapper;

    @Override
    public List<GridProvince> listAll() {
        return gridProvinceMapper.selectList(null);
    }
}
