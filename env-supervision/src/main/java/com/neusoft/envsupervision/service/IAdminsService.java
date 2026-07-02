package com.neusoft.envsupervision.service;

import com.neusoft.envsupervision.entity.Admins;
import java.util.List;

public interface IAdminsService {
    List<Admins> listAll();
    Admins getAdminsByCodeByPass(String adminCode, String password);
}
