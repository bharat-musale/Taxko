package com.Tasko.Registration.Entity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
@Entity
public class Ca_change_request {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long clientId;

	@NotBlank(message = "Name is mandatory")
	private String name;

	@JsonFormat(pattern="yyyy-MM-dd")
	private Date dob;

	@NotBlank(message = "Profession is mandatory")
	private String profession;

	@NotBlank(message = "PAN_No is mandatory")
	private String pan;
	
	private String telephone;

	@NotBlank(message ="Mobile is mandatory")
	@Size(min = 10, max = 10)
	private String mobile;

	private String email;
	
	private Long userid;
	
	private String userpan;
	
	@Column(name ="requestdate")
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date requestdate;
	
	private boolean status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getClientId() {
		return clientId;
	}

	public void setClientId(Long clientId) {
		this.clientId = clientId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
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

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getUserpan() {
		return userpan;
	}

	public void setUserpan(String userpan) {
		this.userpan = userpan;
	}

	public Date getRequestdate() {
		return requestdate;
	}

	public void setRequestdate(Date requestdate) {
		this.requestdate = requestdate;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Ca_change_request [id=" + id + ", clientId=" + clientId + ", name=" + name + ", dob=" + dob
				+ ", profession=" + profession + ", pan=" + pan + ", telephone=" + telephone + ", mobile=" + mobile
				+ ", email=" + email + ", userid=" + userid + ", userpan=" + userpan + ", requestdate=" + requestdate
				+ ", status=" + status + ", getId()=" + getId() + ", getClientId()=" + getClientId() + ", getName()="
				+ getName() + ", getDob()=" + getDob() + ", getProfession()=" + getProfession() + ", getPan()="
				+ getPan() + ", getTelephone()=" + getTelephone() + ", getMobile()=" + getMobile() + ", getEmail()="
				+ getEmail() + ", getUserid()=" + getUserid() + ", getUserpan()=" + getUserpan() + ", getRequestdate()="
				+ getRequestdate() + ", isStatus()=" + isStatus() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

	public Ca_change_request(Long id, Long clientId, @NotBlank(message = "Name is mandatory") String name, Date dob,
			@NotBlank(message = "Profession is mandatory") String profession,
			@NotBlank(message = "PAN_No is mandatory") String pan, String telephone,
			@NotBlank(message = "Mobile is mandatory") @Size(min = 10, max = 10) String mobile, String email,
			Long userid, String userpan, Date requestdate, boolean status) {
		super();
		this.id = id;
		this.clientId = clientId;
		this.name = name;
		this.dob = dob;
		this.profession = profession;
		this.pan = pan;
		this.telephone = telephone;
		this.mobile = mobile;
		this.email = email;
		this.userid = userid;
		this.userpan = userpan;
		this.requestdate = requestdate;
		this.status = status;
	}

	public Ca_change_request() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
