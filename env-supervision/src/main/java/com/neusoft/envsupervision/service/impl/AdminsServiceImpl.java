package com.neusoft.envsupervision.service.impl;

import com.neusoft.envsupervision.entity.Admins;
import com.neusoft.envsupervision.mapper.AdminsMapper;
import com.neusoft.envsupervision.service.IAdminsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminsServiceImpl implements IAdminsService {

    @Autowired
    private AdminsMapper adminsMapper;

    @Override
    public List<Admins> listAll() {
        return adminsMapper.selectList(null);
    }

    @Override
    public Admins getAdminsByCodeByPass(String adminCode, String password) {
        return adminsMapper.getAdminsByCodeByPass(adminCode, password);
    }
}
