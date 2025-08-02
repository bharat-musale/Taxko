package com.Tasko.Registration.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.util.Date;

@Entity
public class MCA_FiledNotFiled
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long mcaid;

    private Long userid;

    private Long subid;

    private String financialYear;

    private String  filednotfiled;

    @Column(name = "last_update_date")
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date lastUpdateDate;

    private String mcaPan;

    private String formType;

    private String category;

    private String fileName;

    private String filePath;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMcaid() {
        return mcaid;
    }

    public void setMcaid(Long mcaid) {
        this.mcaid = mcaid;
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

    public String getFinancialYear() {
        return financialYear;
    }

    public void setFinancialYear(String financialYear) {
        this.financialYear = financialYear;
    }

    public String getFilednotfiled() {
        return filednotfiled;
    }

    public void setFilednotfiled(String filednotfiled) {
        this.filednotfiled = filednotfiled;
    }

    public Date getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public String getMcaPan() {
        return mcaPan;
    }

    public void setMcaPan(String mcaPan) {
        this.mcaPan = mcaPan;
    }

    public String getFormType() {
        return formType;
    }

    public void setFormType(String formType) {
        this.formType = formType;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public MCA_FiledNotFiled(Long id, Long mcaid, Long userid, Long subid, String financialYear, String filednotfiled, Date lastUpdateDate, String mcaPan, String formType, String category, String fileName, String filePath) {
        this.id = id;
        this.mcaid = mcaid;
        this.userid = userid;
        this.subid = subid;
        this.financialYear = financialYear;
        this.filednotfiled = filednotfiled;
        this.lastUpdateDate = lastUpdateDate;
        this.mcaPan = mcaPan;
        this.formType = formType;
        this.category = category;
        this.fileName = fileName;
        this.filePath = filePath;
    }

    public MCA_FiledNotFiled() {
    }

    @Override
    public String toString() {
        return "MCA_FiledNotFiled{" +
                "id=" + id +
                ", mcaid=" + mcaid +
                ", userid=" + userid +
                ", subid=" + subid +
                ", financialYear='" + financialYear + '\'' +
                ", filednotfiled='" + filednotfiled + '\'' +
                ", lastUpdateDate=" + lastUpdateDate +
                ", mcaPan='" + mcaPan + '\'' +
                ", formType='" + formType + '\'' +
                ", category='" + category + '\'' +
                ", fileName='" + fileName + '\'' +
                ", filePath='" + filePath + '\'' +
                '}';
    }
}
