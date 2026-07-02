package com.neusoft.envsupervision.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.envsupervision.entity.Supervisor;
import com.neusoft.envsupervision.mapper.SupervisorMapper;
import com.neusoft.envsupervision.service.ISupervisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupervisorServiceImpl implements ISupervisorService {

    @Autowired
    private SupervisorMapper supervisorMapper;

    @Override
    public List<Supervisor> listAll() {
        return supervisorMapper.selectList(null);
    }

    @Override
    public Supervisor getSupervisorByPhoneAndPassword(String phone, String password) {
        return supervisorMapper.getSupervisorByPhoneAndPassword(phone, password);
    }

    @Override
    public int register(Supervisor supervisor) {
        return supervisorMapper.insert(supervisor);
    }
}
