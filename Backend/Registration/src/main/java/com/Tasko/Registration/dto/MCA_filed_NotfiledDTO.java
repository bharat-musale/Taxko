package com.Tasko.Registration.dto;

import java.util.Date;

public class MCA_filed_NotfiledDTO
{
    private String accountyear;
    private Long filed;
    private Long Notfiled;

    private Date lastUpdateDate;

    public String getAccountyear() {
        return accountyear;
    }

    public void setAccountyear(String accountyear) {
        this.accountyear = accountyear;
    }

    public Long getFiled() {
        return filed;
    }

    public void setFiled(Long filed) {
        this.filed = filed;
    }

    public Long getNotfiled() {
        return Notfiled;
    }

    public void setNotfiled(Long notfiled) {
        Notfiled = notfiled;
    }

    public Date getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public MCA_filed_NotfiledDTO(String accountyear, Long filed, Long notfiled, Date lastUpdateDate) {
        this.accountyear = accountyear;
        this.filed = filed;
        Notfiled = notfiled;
        this.lastUpdateDate = lastUpdateDate;
    }

    public MCA_filed_NotfiledDTO() {
    }
}
