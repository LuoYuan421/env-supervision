package com.neusoft.envsupervision.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.envsupervision.entity.Supervisor;

public interface SupervisorMapper extends BaseMapper<Supervisor> {

    /**
     * 根据手机号和密码查询监督员（登录）
     */
    Supervisor getSupervisorByPhoneAndPassword(String phone, String password);
}
