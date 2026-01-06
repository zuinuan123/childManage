package com.niit.childManage.service;

import com.niit.childManage.pojo.Allocation;
import java.util.List;

public interface AllocationService {
    Allocation getAllocationById(int cid, int uid);
    List<Allocation> getAllAllocations();
    int addAllocation(Allocation allocation);
    int deleteAllocation(int cid, int uid);
}