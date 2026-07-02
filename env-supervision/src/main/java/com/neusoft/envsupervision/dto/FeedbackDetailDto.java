package com.neusoft.envsupervision.dto;

import java.util.Map;

/**
 * 反馈详情 DTO（包含关联对象信息）
 */
public class FeedbackDetailDto {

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

    // 关联对象信息（以 map 形式存储，前端直接通过 key 访问）
    private Map<String, Object> supervisor;
    private Map<String, Object> gridProvince;
    private Map<String, Object> gridCity;
    private Map<String, Object> aqi;
    private Map<String, Object> gridMember;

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
    public Map<String, Object> getSupervisor() { return supervisor; }
    public void setSupervisor(Map<String, Object> supervisor) { this.supervisor = supervisor; }
    public Map<String, Object> getGridProvince() { return gridProvince; }
    public void setGridProvince(Map<String, Object> gridProvince) { this.gridProvince = gridProvince; }
    public Map<String, Object> getGridCity() { return gridCity; }
    public void setGridCity(Map<String, Object> gridCity) { this.gridCity = gridCity; }
    public Map<String, Object> getAqi() { return aqi; }
    public void setAqi(Map<String, Object> aqi) { this.aqi = aqi; }
    public Map<String, Object> getGridMember() { return gridMember; }
    public void setGridMember(Map<String, Object> gridMember) { this.gridMember = gridMember; }
}
