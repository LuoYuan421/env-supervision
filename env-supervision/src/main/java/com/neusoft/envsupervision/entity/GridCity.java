package com.neusoft.envsupervision.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("grid_city")
public class GridCity {
    @TableId(value = "city_id", type = IdType.AUTO)
    private Integer cityId;
    private Integer provinceId;
    private String cityName;
    private String cityCode;
    private String description;
    private String remark;

    public Integer getCityId() { return cityId; }
    public void setCityId(Integer cityId) { this.cityId = cityId; }
    public Integer getProvinceId() { return provinceId; }
    public void setProvinceId(Integer provinceId) { this.provinceId = provinceId; }
    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
    public String getCityCode() { return cityCode; }
    public void setCityCode(String cityCode) { this.cityCode = cityCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
