package com.neusoft.envsupervision.service;

import com.neusoft.envsupervision.entity.GridMember;
import java.util.List;

public interface IGridMemberService {
    List<GridMember> listAll();
    List<GridMember> listByCityId(Integer cityId);

    GridMember getGridMemberByPhoneAndPassword(String phone, String password);

    List<GridMember> getPendingTasksByMemberId(Integer memberId);
}
