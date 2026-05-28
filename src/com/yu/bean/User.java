package com.yu.bean;

import java.util.Random;

public class User {
    //id,用户名，密码，状态
    private String id;
    private String username;
    private String password;
    private boolean status;
    private static final Random random = new Random();

    public User() {
        setId();
        status = true;
    }

    public User(String username, String password) {
        setId();
        this.username = username;
        this.password = password;
        status = true;
    }


    //id格式为 user+随机5位数
    public void setId() {
        StringBuilder sb = new StringBuilder("user");
        for (int i = 0; i < 5; i++) {
            sb.append(random.nextInt(10));
        }
        this.id = sb.toString();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
