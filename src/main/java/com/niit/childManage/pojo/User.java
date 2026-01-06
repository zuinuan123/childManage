package com.niit.childManage.pojo;

public class User {
    private int uid;
    private String uname;
    private int state;
    private String course;

    // getter 和 setter
    public int getUid() { return uid; }
    public void setUid(int uid) { this.uid = uid; }

    public String getUname() { return uname; }
    public void setUname(String uname) { this.uname = uname; }

    public int getState() { return state; }
    public void setState(int state) { this.state = state; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
