package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.Admins;
import com.neusoft.envsupervision.service.IAdminsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admins")
public class AdminsController {

    @Autowired
    private IAdminsService adminsService;

    @GetMapping("/listAll")
    public List<Admins> listAll() {
        return adminsService.listAll();
    }

    @PostMapping("/getAdminsByCodeByPass")
    public Admins getAdminsByCodeByPass(@RequestBody Admins admins) {
        return adminsService.getAdminsByCodeByPass(admins.getAdminCode(), admins.getPassword());
    }
}
