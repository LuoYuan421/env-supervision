package com.neusoft.envsupervision.entity;

public class StatisticsResult {

    private String name;
    private Integer value;

    public StatisticsResult() {}

    public StatisticsResult(String name, Integer value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }
}
