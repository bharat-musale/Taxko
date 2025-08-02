package com.Tasko.Registration.Entity;

import java.util.Arrays;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Client_bank_detail {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    
	@Column(unique=true)
    private String pan;

    @Column(name = "QR_Code",  length = 100000)
    private byte[] qrCode;

    @Column(name = "UPI_ID")
    private String upiId;

    private String bank_name;

    private String accountName;

    private String accountNumber;

    @Column(name = "IFSC")
    private String ifsc;
    
    private String upiNumber;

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

	public byte[] getQrCode() {
		return qrCode;
	}

	public void setQrCode(byte[] qrCode) {
		this.qrCode = qrCode;
	}

	public String getUpiId() {
		return upiId;
	}

	public void setUpiId(String upiId) {
		this.upiId = upiId;
	}

	public String getBank_name() {
		return bank_name;
	}

	public void setBank_name(String bank_name) {
		this.bank_name = bank_name;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getUpiNumber() {
		return upiNumber;
	}

	public void setUpiNumber(String upiNumber) {
		this.upiNumber = upiNumber;
	}

	@Override
	public String toString() {
		return "Client_bank_detail [id=" + id + ", pan=" + pan + ", qrCode=" + Arrays.toString(qrCode) + ", upiId="
				+ upiId + ", bank_name=" + bank_name + ", accountName=" + accountName + ", accountNumber="
				+ accountNumber + ", ifsc=" + ifsc + ", upiNumber=" + upiNumber + ", getId()=" + getId() + ", getPan()="
				+ getPan() + ", getQrCode()=" + Arrays.toString(getQrCode()) + ", getUpiId()=" + getUpiId()
				+ ", getBank_name()=" + getBank_name() + ", getAccountName()=" + getAccountName()
				+ ", getAccountNumber()=" + getAccountNumber() + ", getIfsc()=" + getIfsc() + ", getUpiNumber()="
				+ getUpiNumber() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}

	public Client_bank_detail(Long id, String pan, byte[] qrCode, String upiId, String bank_name, String accountName,
			String accountNumber, String ifsc, String upiNumber) {
		super();
		this.id = id;
		this.pan = pan;
		this.qrCode = qrCode;
		this.upiId = upiId;
		this.bank_name = bank_name;
		this.accountName = accountName;
		this.accountNumber = accountNumber;
		this.ifsc = ifsc;
		this.upiNumber = upiNumber;
	}

	public Client_bank_detail() {
		super();
		// TODO Auto-generated constructor stub
	}


}
