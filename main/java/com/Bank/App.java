package com.Bank;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.Bank.Config.BankConfig;
import com.Bank.service.UserService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new AnnotationConfigApplicationContext(BankConfig.class);
       UserService userService = context.getBean(UserService.class);
       userService.userRegistration();
    }
}
