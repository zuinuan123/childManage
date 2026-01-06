package com.niit.childManage.service.impl;

import com.niit.childManage.mapper.ClassesMapper;
import com.niit.childManage.pojo.Classes;
import com.niit.childManage.service.ClassesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClassesServiceImpl implements ClassesService {

    @Autowired
    private ClassesMapper classesMapper;

    @Override
    public Classes getClassesById(int cid) {
        return classesMapper.selectById(cid);
    }

    @Override
    public List<Classes> getAllClasses() {
        return classesMapper.selectAll();
    }

    @Override
    public int addClasses(Classes classes) {
        return classesMapper.insert(classes);
    }

    @Override
    public int updateClasses(Classes classes) {
        return classesMapper.update(classes);
    }

    @Override
    public int deleteClasses(int cid) {
        return classesMapper.delete(cid);
    }
}
