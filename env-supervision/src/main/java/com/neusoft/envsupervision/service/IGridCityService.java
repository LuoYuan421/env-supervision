package com.neusoft.envsupervision.service;

import com.neusoft.envsupervision.entity.GridCity;
import java.util.List;

public interface IGridCityService {
    List<GridCity> listAll();
    List<GridCity> listByProvinceId(Integer provinceId);
}
