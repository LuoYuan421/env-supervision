package com.neusoft.envsupervision.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("grid_member")
public class GridMember {

    @TableId(value = "member_id", type = IdType.AUTO)
    private Integer memberId;
    private String name;
    private String phone;
    private String password;
    private Integer provinceId;
    private Integer cityId;
    private String role;
    private String remark;

    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer memberId) { this.memberId = memberId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Integer getProvinceId() { return provinceId; }
    public void setProvinceId(Integer provinceId) { this.provinceId = provinceId; }
    public Integer getCityId() { return cityId; }
    public void setCityId(Integer cityId) { this.cityId = cityId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
