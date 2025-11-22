package com.Bank.Entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class UserInformation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "User_Id")
	private int userId;
	@Column(nullable = false,name = "User_Name")
	private String name;
	@Column(nullable = false,unique = true,name = "Mobile_No")
	private long mobileNumber;
	@Column(nullable = false,unique = true,name = "User_eMail")
	private String eMailId;
	@Column(nullable = false,name = "User_Address")
	private String address;
	@Column(nullable = false,name = "User_Gender")
	private String gender;
	@Column(nullable = false,unique = true,name = "User_AadharNo")
	private long aadharNo;
	@Column(nullable = false,unique = true,name = "User_AccountNo")
	private long accountNo;
	@Column(nullable = false,unique = true,name = "User_Pin")
	private int pin;
	@Column(nullable = false,name = "IFSC_Code")
	private String ifscCode;
	@Column(nullable = false,unique = true,name = "User_PanNo")
	private String panNo;
	@Column(nullable = false)
	private double Amount;
	public UserInformation() {
	}
	public UserInformation(int userId, String name, long mobileNumber, String eMailId, String address, String gender,
			long aadharNo, long accountNo, int pin, String ifscCode, String panNo, double amount) {
		this.userId = userId;
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.eMailId = eMailId;
		this.address = address;
		this.gender = gender;
		this.aadharNo = aadharNo;
		this.accountNo = accountNo;
		this.pin = pin;
		this.ifscCode = ifscCode;
		this.panNo = panNo;
		Amount = amount;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String geteMailId() {
		return eMailId;
	}
	public void seteMailId(String eMailId) {
		this.eMailId = eMailId;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public long getAadharNo() {
		return aadharNo;
	}
	public void setAadharNo(long aadharNo) {
		this.aadharNo = aadharNo;
	}
	public long getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	public String getPanNo() {
		return panNo;
	}
	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
	public double getAmount() {
		return Amount;
	}
	public void setAmount(double amount) {
		Amount = amount;
	}	
}
