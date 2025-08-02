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
public class Client_Registation_Form
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
	private String invest_now_email;
	private String address;
	private String pin_code;
	private String state;
	private String residential_status;

	@NotBlank(message ="Category is mandatory")
	private String category;

	private Long userid;
	private String password;

	private String imageName;

	private String imagePath;

	private Long subUserId;

	private String familyId;

	private String fRelation;

	@Column(unique=true)
	private String gstin;

	private String gstinname;

	private String gstinaddress;

	public Long getClientId() {
		return clientId;
	}

	public String getName() {
		return name;
	}

	public Date getDob() {
		return dob;
	}

	public String getProfession() {
		return profession;
	}

	public String getPan() {
		return pan;
	}

	public String getTelephone() {
		return telephone;
	}

	public String getMobile() {
		return mobile;
	}

	public String getEmail() {
		return email;
	}

	public String getInvest_now_email() {
		return invest_now_email;
	}

	public String getAddress() {
		return address;
	}

	public String getPin_code() {
		return pin_code;
	}

	public String getState() {
		return state;
	}

	public String getResidential_status() {
		return residential_status;
	}

	public String getCategory() {
		return category;
	}

	public Long getUserid() {
		return userid;
	}

	public String getPassword() {
		return password;
	}

	public String getImageName() {
		return imageName;
	}

	public String getImagePath() {
		return imagePath;
	}

	public Long getSubUserId() {
		return subUserId;
	}

	public String getFamilyId() {
		return familyId;
	}

	public String getfRelation() {
		return fRelation;
	}

	public String getGstin() {
		return gstin;
	}

	public String getGstinname() {
		return gstinname;
	}

	public String getGstinaddress() {
		return gstinaddress;
	}

	public void setClientId(Long clientId) {
		this.clientId = clientId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setInvest_now_email(String invest_now_email) {
		this.invest_now_email = invest_now_email;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setPin_code(String pin_code) {
		this.pin_code = pin_code;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void setResidential_status(String residential_status) {
		this.residential_status = residential_status;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public void setSubUserId(Long subUserId) {
		this.subUserId = subUserId;
	}

	public void setFamilyId(String familyId) {
		this.familyId = familyId;
	}

	public void setfRelation(String fRelation) {
		this.fRelation = fRelation;
	}

	public void setGstin(String gstin) {
		this.gstin = gstin;
	}

	public void setGstinname(String gstinname) {
		this.gstinname = gstinname;
	}

	public void setGstinaddress(String gstinaddress) {
		this.gstinaddress = gstinaddress;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Client_Registation_Form [clientId=");
		builder.append(clientId);
		builder.append(", name=");
		builder.append(name);
		builder.append(", dob=");
		builder.append(dob);
		builder.append(", profession=");
		builder.append(profession);
		builder.append(", pan=");
		builder.append(pan);
		builder.append(", telephone=");
		builder.append(telephone);
		builder.append(", mobile=");
		builder.append(mobile);
		builder.append(", email=");
		builder.append(email);
		builder.append(", invest_now_email=");
		builder.append(invest_now_email);
		builder.append(", address=");
		builder.append(address);
		builder.append(", pin_code=");
		builder.append(pin_code);
		builder.append(", state=");
		builder.append(state);
		builder.append(", residential_status=");
		builder.append(residential_status);
		builder.append(", category=");
		builder.append(category);
		builder.append(", userid=");
		builder.append(userid);
		builder.append(", password=");
		builder.append(password);
		builder.append(", imageName=");
		builder.append(imageName);
		builder.append(", imagePath=");
		builder.append(imagePath);
		builder.append(", subUserId=");
		builder.append(subUserId);
		builder.append(", familyId=");
		builder.append(familyId);
		builder.append(", fRelation=");
		builder.append(fRelation);
		builder.append(", gstin=");
		builder.append(gstin);
		builder.append(", gstinname=");
		builder.append(gstinname);
		builder.append(", gstinaddress=");
		builder.append(gstinaddress);
		builder.append(", getClientId()=");
		builder.append(getClientId());
		builder.append(", getName()=");
		builder.append(getName());
		builder.append(", getDob()=");
		builder.append(getDob());
		builder.append(", getProfession()=");
		builder.append(getProfession());
		builder.append(", getPan()=");
		builder.append(getPan());
		builder.append(", getTelephone()=");
		builder.append(getTelephone());
		builder.append(", getMobile()=");
		builder.append(getMobile());
		builder.append(", getEmail()=");
		builder.append(getEmail());
		builder.append(", getInvest_now_email()=");
		builder.append(getInvest_now_email());
		builder.append(", getAddress()=");
		builder.append(getAddress());
		builder.append(", getPin_code()=");
		builder.append(getPin_code());
		builder.append(", getState()=");
		builder.append(getState());
		builder.append(", getResidential_status()=");
		builder.append(getResidential_status());
		builder.append(", getCategory()=");
		builder.append(getCategory());
		builder.append(", getUserid()=");
		builder.append(getUserid());
		builder.append(", getPassword()=");
		builder.append(getPassword());
		builder.append(", getImageName()=");
		builder.append(getImageName());
		builder.append(", getImagePath()=");
		builder.append(getImagePath());
		builder.append(", getSubUserId()=");
		builder.append(getSubUserId());
		builder.append(", getFamilyId()=");
		builder.append(getFamilyId());
		builder.append(", getfRelation()=");
		builder.append(getfRelation());
		builder.append(", getGstin()=");
		builder.append(getGstin());
		builder.append(", getGstinname()=");
		builder.append(getGstinname());
		builder.append(", getGstinaddress()=");
		builder.append(getGstinaddress());
		builder.append(", getClass()=");
		builder.append(getClass());
		builder.append(", hashCode()=");
		builder.append(hashCode());
		builder.append(", toString()=");
		builder.append(super.toString());
		builder.append("]");
		return builder.toString();
	}

	public Client_Registation_Form(Long clientId, @NotBlank(message = "Name is mandatory") String name, Date dob,
			@NotBlank(message = "Profession is mandatory") String profession,
			@NotBlank(message = "PAN_No is mandatory") String pan, String telephone,
			@NotBlank(message = "Mobile is mandatory") @Size(min = 10, max = 10) String mobile, String email,
			String invest_now_email, String address, String pin_code, String state, String residential_status,
			@NotBlank(message = "Category is mandatory") String category, Long userid, String password,
			String imageName, String imagePath, Long subUserId, String familyId, String fRelation, String gstin,
			String gstinname, String gstinaddress) {
		super();
		this.clientId = clientId;
		this.name = name;
		this.dob = dob;
		this.profession = profession;
		this.pan = pan;
		this.telephone = telephone;
		this.mobile = mobile;
		this.email = email;
		this.invest_now_email = invest_now_email;
		this.address = address;
		this.pin_code = pin_code;
		this.state = state;
		this.residential_status = residential_status;
		this.category = category;
		this.userid = userid;
		this.password = password;
		this.imageName = imageName;
		this.imagePath = imagePath;
		this.subUserId = subUserId;
		this.familyId = familyId;
		this.fRelation = fRelation;
		this.gstin = gstin;
		this.gstinname = gstinname;
		this.gstinaddress = gstinaddress;
	}

	public Client_Registation_Form() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
