package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.Supervisor;
import com.neusoft.envsupervision.service.ISupervisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/supervisor")
public class SupervisorController {

    @Autowired
    private ISupervisorService supervisorService;

    @GetMapping("/listAll")
    public List<Supervisor> listAll() {
        return supervisorService.listAll();
    }

    @PostMapping("/getSupervisorByIdByPass")
    public Supervisor getSupervisorByPhoneAndPassword(@RequestBody Supervisor supervisor) {
        return supervisorService.getSupervisorByPhoneAndPassword(supervisor.getPhone(), supervisor.getPassword());
    }

    @PostMapping("/register")
    public int register(@RequestBody Supervisor supervisor) {
        return supervisorService.register(supervisor);
    }
}
