package com.stefanosmar.springboot;

public class LoginRequest {
    private String name;
    private String password;
    private boolean isLogin;

    public String getName() {
        return name; }

    public void setName(String name) {
        this.name = name; }

    public String getPassword() {
        return password; }

    public void setPassword(String password) {
        this.password = password; }

    public boolean isIsLogin() {
        return isLogin; }

    public void setIsLogin(boolean isLogin) {
        this.isLogin = isLogin; }
}