package com.neusoft.envsupervision.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.envsupervision.entity.GridMember;

public interface GridMemberMapper extends BaseMapper<GridMember> {

    GridMember getGridMemberByPhoneAndPassword(String phone, String password);
}
