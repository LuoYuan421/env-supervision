package com.neusoft.envsupervision.service;

import com.neusoft.envsupervision.entity.Supervisor;
import java.util.List;

public interface ISupervisorService {
    List<Supervisor> listAll();

    /**
     * 根据手机号和密码查询监督员（登录）
     */
    Supervisor getSupervisorByPhoneAndPassword(String phone, String password);

    /**
     * 注册监督员
     */
    int register(Supervisor supervisor);
}
