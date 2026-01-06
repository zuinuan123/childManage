package com.niit.childManage.pojo;

public class Course {
    private Integer course; // 主键，自增
    private String coname;  // 课程名

    public Integer getCourse() {
        return course;
    }

    public void setCourse(Integer course) {
        this.course = course;
    }

    public String getConame() {
        return coname;
    }

    public void setConame(String coname) {
        this.coname = coname;
    }
}