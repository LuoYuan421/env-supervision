package com.neusoft.envsupervision.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.envsupervision.entity.AqiFeedback;
import com.neusoft.envsupervision.entity.GridMember;
import com.neusoft.envsupervision.mapper.AqiFeedbackMapper;
import com.neusoft.envsupervision.mapper.GridMemberMapper;
import com.neusoft.envsupervision.service.IGridMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GridMemberServiceImpl implements IGridMemberService {

    @Autowired
    private GridMemberMapper gridMemberMapper;

    @Autowired
    private AqiFeedbackMapper aqiFeedbackMapper;

    @Override
    public List<GridMember> listAll() {
        return gridMemberMapper.selectList(null);
    }

    @Override
    public List<GridMember> listByCityId(Integer cityId) {
        QueryWrapper<GridMember> qw = new QueryWrapper<>();
        qw.eq("city_id", cityId);
        return gridMemberMapper.selectList(qw);
    }

    @Override
    public GridMember getGridMemberByPhoneAndPassword(String phone, String password) {
        return gridMemberMapper.getGridMemberByPhoneAndPassword(phone, password);
    }

    @Override
    public List<GridMember> getPendingTasksByMemberId(Integer memberId) {
        // 使用AqiFeedbackMapper查询该网格员的待处理反馈（state=0或1）
        QueryWrapper<AqiFeedback> qw = new QueryWrapper<>();
        qw.eq("member_id", memberId)
           .in("state", 0, 1)
           .orderByDesc("af_id");
        List<AqiFeedback> tasks = aqiFeedbackMapper.selectList(qw);
        // 该方法返回类型为List<GridMember>，但实际意图是获取待办任务
        // 为了不改变接口定义，返回一个包含member信息的列表
        GridMember member = gridMemberMapper.selectById(memberId);
        if (member == null) {
            return List.of();
        }
        member.setRemark("待处理任务数: " + tasks.size());
        return List.of(member);
    }
}
