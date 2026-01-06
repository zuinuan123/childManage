package com.niit.childManage.service.impl;

import com.niit.childManage.mapper.AllocationMapper;
import com.niit.childManage.pojo.Allocation;
import com.niit.childManage.service.AllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AllocationServiceImpl implements AllocationService {

    @Autowired
    private AllocationMapper allocationMapper;

    @Override
    public Allocation getAllocationById(int cid, int uid) {
        return allocationMapper.selectById(cid, uid);
    }

    @Override
    public List<Allocation> getAllAllocations() {
        return allocationMapper.selectAll();
    }

    @Override
    public int addAllocation(Allocation allocation) {
        return allocationMapper.insert(allocation);
    }

    @Override
    public int deleteAllocation(int cid, int uid) {
        return allocationMapper.delete(cid, uid);
    }
}