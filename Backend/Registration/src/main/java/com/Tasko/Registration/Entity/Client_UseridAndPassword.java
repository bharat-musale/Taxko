package com.Tasko.Registration.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Client_UseridAndPassword
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pan;

    private String userName;

    private String password;

    private String category;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Client_UseridAndPassword(Long id, String pan, String userName, String password, String category) {
        this.id = id;
        this.pan = pan;
        this.userName = userName;
        this.password = password;
        this.category = category;
    }

    public Client_UseridAndPassword() {
    }

    @Override
    public String toString() {
        return "Client_UseridAndPassword{" +
                "id=" + id +
                ", pan='" + pan + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}
