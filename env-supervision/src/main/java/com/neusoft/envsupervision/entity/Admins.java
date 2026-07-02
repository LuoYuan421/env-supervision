package com.neusoft.envsupervision.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("admins")
public class Admins {
    @TableId(value = "admin_id", type = IdType.AUTO)
    private Integer adminId;
    private String adminCode;
    private String username;
    private String password;
    private String name;
    private String phone;
    private String email;
    private String role;
    private String remark;

    public Integer getAdminId() { return adminId; }
    public void setAdminId(Integer adminId) { this.adminId = adminId; }
    public String getAdminCode() { return adminCode; }
    public void setAdminCode(String adminCode) { this.adminCode = adminCode; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
