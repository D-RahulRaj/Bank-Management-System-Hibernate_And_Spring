package com.Bank.Config;

import java.util.Scanner;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.Bank")
public class BankConfig {
	@Bean
	public Scanner scannerClassBean() {
		return new Scanner(System.in);
	}
	@Bean
	public EntityManagerFactory EntityManagerFactoryBean() {
		return Persistence.createEntityManagerFactory("Bank_Management_System_Hibernate_And_Spring");
	}
	@Bean
	public EntityManager EntityManagerBean(EntityManagerFactory factory) {
		return factory.createEntityManager();
	}
	@Bean
	public EntityTransaction EntityTransactionBean(EntityManager manager) {
		return manager.getTransaction();
	}
}
