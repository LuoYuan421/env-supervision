package com.neusoft.envsupervision.controller;

import com.neusoft.envsupervision.entity.GridMember;
import com.neusoft.envsupervision.service.IGridMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/gridMember")
public class GridMemberController {

    @Autowired
    private IGridMemberService gridMemberService;

    @GetMapping("/listAll")
    public List<GridMember> listAll() {
        return gridMemberService.listAll();
    }

    @GetMapping("/listByCityId")
    public List<GridMember> listByCityId(@RequestParam Integer cityId) {
        return gridMemberService.listByCityId(cityId);
    }

    @PostMapping("/getGridMemberByPhoneAndPassword")
    public GridMember getGridMemberByPhoneAndPassword(@RequestBody GridMember gridMember) {
        return gridMemberService.getGridMemberByPhoneAndPassword(gridMember.getPhone(), gridMember.getPassword());
    }
}
