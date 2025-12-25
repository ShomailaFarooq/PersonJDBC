package com.demo.test;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Person;
import com.demo.exceptions.PersonAlreadyExistsException;
import com.demo.exceptions.PersonsNotAddedException;
import com.demo.service.PersonService;
import com.demo.service.PersonServiceImpl;

public class TestPerson {
	
	    public static void main(String[] args) {
		
		PersonService pservice=new PersonServiceImpl();
		int choice=0;
		do {
			
			System.out.println("1. Add product\n2. Update person\n3..display all\n4. display by city\n"
					+ "5.add two persons\n6.Exit");
			Scanner sc=new Scanner(System.in);
			choice=sc.nextInt();
			switch(choice)
			{
			case 1:
				try {
					pservice.addPerson();
				} catch (PersonAlreadyExistsException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 2:
				pservice.updateProduct();
				break;
			case 3:
				pservice.findAll();
				break;
			case 4:
				System.out.println("Enter city");
				String city=sc.next();
				List<Person> p=pservice.findByCity(city);
				p.stream().forEach(System.out::println);
				break;
				
			case 5:
				try {
					pservice.addTwo();
				} catch (PersonsNotAddedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 6:
				pservice.closeConnection();
				sc.close();
				System.out.println("Thank you for visiting.....");
				break;
			}}while(choice!=5);
		
	 }
}

