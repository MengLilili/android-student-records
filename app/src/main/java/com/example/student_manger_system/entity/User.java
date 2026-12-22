package com.example.student_manger_system.entity;

import com.example.student_manger_system.Log_in_Activity;

public class User {
    public int id; // 序号
    public String UserName; // 姓名
    public String Passward; // 密码

    public String getUserpass() {
        return Passward;
    }
    public void setUserpass(String userpass) {
        this.Passward = userpass;
    }
    public String getUserName() {
        return UserName;
    }
    public void setUsername(String username) {
        this.UserName = username;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public User(){

    }

    public User(String UserName, String Passward) {
        this.UserName = UserName;
        this.Passward = Passward;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", UserName='" + UserName + '\'' +
                ", Passward=" + Passward +
                '}';
    }
}
