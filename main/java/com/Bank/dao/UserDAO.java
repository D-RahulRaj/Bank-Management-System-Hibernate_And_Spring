package com.Bank.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.Bank.Entity.UserInformation;

@Component
public class UserDAO {
	@Autowired
	EntityManagerFactory entityManagerFactory;
	@Autowired
	EntityManager entityManager;
	@Autowired
	EntityTransaction transaction;
	
	public void insertUserDetails(UserInformation userInformation) {
		transaction.begin();
		entityManager.persist(userInformation);
		transaction.commit();
	}
}
