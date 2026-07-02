package com.neusoft.envsupervision.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("grid_province")
public class GridProvince {
    @TableId(value = "province_id", type = IdType.AUTO)
    private Integer provinceId;
    private String provinceName;
    private String provinceCode;
    private String description;
    private String remark;

    public Integer getProvinceId() { return provinceId; }
    public void setProvinceId(Integer provinceId) { this.provinceId = provinceId; }
    public String getProvinceName() { return provinceName; }
    public void setProvinceName(String provinceName) { this.provinceName = provinceName; }
    public String getProvinceCode() { return provinceCode; }
    public void setProvinceCode(String provinceCode) { this.provinceCode = provinceCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
