package com.utu.demo.domain;

public class ViewInfo {
    private User user;
    private Driver driver;
    public ViewInfo(User user) {
        Driver driver = new Driver();
        this.user = user;
        this.driver = driver;
    }
//
    public ViewInfo(Driver driver) {
        User user = new User();
        this.user = user;
        this.driver = driver;
    }
//
//    public ViewInfo(UserInfo userInfo, Address address) {
//        this.userInfo = userInfo;
//        this.address = address;
//    }

    public ViewInfo(User user, Driver driver) {
        this.user = user;
        this.driver = driver;
    }

}
