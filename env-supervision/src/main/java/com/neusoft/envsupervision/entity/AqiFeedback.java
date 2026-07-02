package com.neusoft.envsupervision.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("aqi_feedback")
public class AqiFeedback {

    @TableId(value = "af_id", type = IdType.AUTO)
    private Integer afId;
    private String telId;
    private Integer provinceId;
    private Integer cityId;
    private String address;
    private String information;
    private Integer estimatedGrade;
    private String afDate;
    private String afTime;
    private Integer state;
    private Integer memberId;
    private String remark;
    private Integer actualSo2;
    private Integer actualCo;
    private Integer actualSpm;
    private Integer actualGrade;

    public Integer getAfId() { return afId; }
    public void setAfId(Integer afId) { this.afId = afId; }
    public String getTelId() { return telId; }
    public void setTelId(String telId) { this.telId = telId; }
    public Integer getProvinceId() { return provinceId; }
    public void setProvinceId(Integer provinceId) { this.provinceId = provinceId; }
    public Integer getCityId() { return cityId; }
    public void setCityId(Integer cityId) { this.cityId = cityId; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getInformation() { return information; }
    public void setInformation(String information) { this.information = information; }
    public Integer getEstimatedGrade() { return estimatedGrade; }
    public void setEstimatedGrade(Integer estimatedGrade) { this.estimatedGrade = estimatedGrade; }
    public String getAfDate() { return afDate; }
    public void setAfDate(String afDate) { this.afDate = afDate; }
    public String getAfTime() { return afTime; }
    public void setAfTime(String afTime) { this.afTime = afTime; }
    public Integer getState() { return state; }
    public void setState(Integer state) { this.state = state; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer memberId) { this.memberId = memberId; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Integer getActualSo2() { return actualSo2; }
    public void setActualSo2(Integer actualSo2) { this.actualSo2 = actualSo2; }
    public Integer getActualCo() { return actualCo; }
    public void setActualCo(Integer actualCo) { this.actualCo = actualCo; }
    public Integer getActualSpm() { return actualSpm; }
    public void setActualSpm(Integer actualSpm) { this.actualSpm = actualSpm; }
    public Integer getActualGrade() { return actualGrade; }
    public void setActualGrade(Integer actualGrade) { this.actualGrade = actualGrade; }
}
