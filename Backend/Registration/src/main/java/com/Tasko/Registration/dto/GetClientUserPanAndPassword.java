package com.Tasko.Registration.dto;

public class GetClientUserPanAndPassword
{
    private String pan;

    private String password;

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public GetClientUserPanAndPassword(String pan, String password) {
        this.pan = pan;
        this.password = password;
    }
}
