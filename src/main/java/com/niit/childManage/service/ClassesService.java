package com.niit.childManage.service;

import com.niit.childManage.pojo.Classes;
import java.util.List;

public interface ClassesService {
    Classes getClassesById(int cid);
    List<Classes> getAllClasses();
    int addClasses(Classes classes);
    int updateClasses(Classes classes);
    int deleteClasses(int cid);
}