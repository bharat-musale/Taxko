package com.Tasko.Registration.Entity;

import jakarta.persistence.*;

@Entity
public class MCA_Director
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String directorPan;

    private String mobile;

    private String companyPan;

    private Long mcaid;

    @Column(name = "DIN_No")
    private Long din_no;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDirectorPan() {
        return directorPan;
    }

    public void setDirectorPan(String directorPan) {
        this.directorPan = directorPan;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getCompanyPan() {
        return companyPan;
    }

    public void setCompanyPan(String companyPan) {
        this.companyPan = companyPan;
    }

    public Long getMcaid() {
        return mcaid;
    }

    public void setMcaid(Long mcaid) {
        this.mcaid = mcaid;
    }

    public Long getDin_no() {
        return din_no;
    }

    public void setDin_no(Long din_no) {
        this.din_no = din_no;
    }

    public MCA_Director(Long id, String name, String directorPan, String mobile, String companyPan, Long mcaid, Long din_no) {
        this.id = id;
        this.name = name;
        this.directorPan = directorPan;
        this.mobile = mobile;
        this.companyPan = companyPan;
        this.mcaid = mcaid;
        this.din_no = din_no;
    }

    public MCA_Director() {
    }

    @Override
    public String toString() {
        return "MCA_Director{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", directorPan='" + directorPan + '\'' +
                ", mobile='" + mobile + '\'' +
                ", companyPan='" + companyPan + '\'' +
                ", mcaid=" + mcaid +
                ", din_no=" + din_no +
                '}';
    }
}
