package com.neusoft.envsupervision.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.envsupervision.entity.Admins;

public interface AdminsMapper extends BaseMapper<Admins> {
    Admins getAdminsByCodeByPass(String adminCode, String password);
}
