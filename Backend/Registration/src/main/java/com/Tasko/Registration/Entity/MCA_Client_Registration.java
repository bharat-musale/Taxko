package com.Tasko.Registration.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.util.Date;
import java.util.List;

@Entity
public class MCA_Client_Registration
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String category;

    private String companyCategory;

    private String companyName;

    @JsonFormat(pattern="yyyy-MM-dd")
    private Date doi;

    private String objective;

    @Column(unique = true)
    private String pan;

    private Long userid;

    private Long subid;
    private String telephone;

    @Size(min = 10, max = 10)
    private String mobile;

    private String email;

    private String address;

    private String pincode;

    private String state;

    private String status;

    private String investNowEmail;

    @JsonFormat(pattern="yyyy-MM-dd")
    private Date regDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCompanyCategory() {
        return companyCategory;
    }

    public void setCompanyCategory(String companyCategory) {
        this.companyCategory = companyCategory;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Date getDoi() {
        return doi;
    }

    public void setDoi(Date doi) {
        this.doi = doi;
    }

    public String getObjective() {
        return objective;
    }

    public void setObjective(String objective) {
        this.objective = objective;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public Long getSubid() {
        return subid;
    }

    public void setSubid(Long subid) {
        this.subid = subid;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInvestNowEmail() {
        return investNowEmail;
    }

    public void setInvestNowEmail(String investNowEmail) {
        this.investNowEmail = investNowEmail;
    }

    public Date getRegDate() {
        return regDate;
    }

    public void setRegDate(Date regDate) {
        this.regDate = regDate;
    }

    public MCA_Client_Registration(Long id, String category, String companyCategory, String companyName, Date doi, String objective, String pan, Long userid, Long subid, String telephone, String mobile, String email, String address, String pincode, String state, String status, String investNowEmail, Date regDate) {
        this.id = id;
        this.category = category;
        this.companyCategory = companyCategory;
        this.companyName = companyName;
        this.doi = doi;
        this.objective = objective;
        this.pan = pan;
        this.userid = userid;
        this.subid = subid;
        this.telephone = telephone;
        this.mobile = mobile;
        this.email = email;
        this.address = address;
        this.pincode = pincode;
        this.state = state;
        this.status = status;
        this.investNowEmail = investNowEmail;
        this.regDate = regDate;
    }

    public MCA_Client_Registration() {
    }

    @Override
    public String toString() {
        return "MCA_Client_Registration{" +
                "id=" + id +
                ", category='" + category + '\'' +
                ", companyCategory='" + companyCategory + '\'' +
                ", companyName='" + companyName + '\'' +
                ", doi=" + doi +
                ", objective='" + objective + '\'' +
                ", pan='" + pan + '\'' +
                ", userid=" + userid +
                ", subid=" + subid +
                ", telephone='" + telephone + '\'' +
                ", mobile='" + mobile + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", pincode='" + pincode + '\'' +
                ", state='" + state + '\'' +
                ", status='" + status + '\'' +
                ", investNowEmail='" + investNowEmail + '\'' +
                ", regDate=" + regDate +
                '}';
    }
}
