package com.Bank.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.Bank.Entity.UserInformation;
import com.Bank.dao.UserDAO;
@Component
public class UserService {
	@Autowired
	Scanner scanner;
	@Autowired
	UserDAO userDAO;
	public void userRegistration() {
		System.out.print("Enter User Name : ");
		String name  = scanner.next();
		System.out.print("Enter User Mobile No : ");
		long mbNo  = scanner.nextLong();
		System.out.print("Enter User Email : ");
		String Email  = scanner.next();
		System.out.print("Enter User Address : ");
		String Address  = scanner.next();
		System.out.print("Enter User Gender : ");
		String gender  = scanner.next();
		System.out.print("Enter User Aadhar-No : ");
		long aadharNo  = scanner.nextLong();
		System.out.print("Enter User Account-No : ");
		long accountNo  = scanner.nextLong();
		System.out.print("Enter User Pin : ");
		int AccPin  = scanner.nextInt();
		System.out.print("Enter User IFSC Code : ");
		String ifscCode  = scanner.next();
		System.out.print("Enter User Pan-No : ");
		String panNo  = scanner.next();
		System.out.print("Enter User Amount : ");
		double amt  = scanner.nextDouble();
		UserInformation Userinfo = new UserInformation();
		Userinfo.setName(name);
		Userinfo.setMobileNumber(mbNo);
		Userinfo.seteMailId(Email);
		Userinfo.setAddress(Address);
		Userinfo.setGender(gender);
		Userinfo.setAadharNo(aadharNo);
		Userinfo.setAccountNo(accountNo);
		Userinfo.setPin(AccPin);
		Userinfo.setIfscCode(ifscCode);
		Userinfo.setPanNo(panNo);
		Userinfo.setAmount(amt);
		userDAO.insertUserDetails(Userinfo); // DAO Method
		System.out.println(">> DATA INSERTED <<");
	}
}
