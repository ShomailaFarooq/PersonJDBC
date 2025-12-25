package com.demo.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Person;
import com.demo.dao.MyFactory;
import com.demo.dao.PersonStore;
import com.demo.exceptions.PersonAlreadyExistsException;
import com.demo.exceptions.PersonsNotAddedException;


public class PersonServiceImpl implements PersonService{
	private PersonStore personStore;
	
    public PersonServiceImpl() {
		super();
		this.personStore = MyFactory.getPersonStore();
	}

	private static SimpleDateFormat sdf;
    static{
  	  sdf=new SimpleDateFormat("dd/MM/yy");
    }
    Scanner sc=new Scanner(System.in);
    
	@Override
	public void addPerson() throws PersonAlreadyExistsException, SQLException {
		
		System.out.println("enter id");
		int id=sc.nextInt();
		System.out.println("enetr name");
		String nm=sc.next();
		System.out.println("enter location-city");
		String location= sc.next();
		System.out.println("enter date");
		String dt=sc.next();
		Date date=null;
		try {
			date=sdf.parse(dt);
		Person p=new Person(id,nm,location,date);
		personStore.addProduct(p);} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	@Override
	public void updateProduct() {
		System.out.println("enter details of person to be updated: ");
		System.out.println("enter id");
		int id=sc.nextInt();
		System.out.println("enter name");
		String nm=sc.next();
		System.out.println("enter location-city");
		String location= sc.next();
		System.out.println("enter date");
		String dt=sc.next();
		Date date=null;
		try {
			date=sdf.parse(dt);
		Person p=new Person(id,nm,location,date);
		personStore.updatePerson(p);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void findAll() {
		List<Person> plist=personStore.getAllPersons();
		plist.stream().forEach(System.out::println);
		
	}
	@Override
	public void addTwo() throws PersonsNotAddedException, SQLException {
		Person p1=null,p2=null;
		System.out.println("Enter details of 1st person: ");
		System.out.println("enter id");
		int id1=sc.nextInt();
		System.out.println("enter name");
		String nm1=sc.next();
		System.out.println("enter location-city");
		String location1= sc.next();
		System.out.println("enter date");
		String dt1=sc.next();
		Date date1=null;
		try {
			date1=sdf.parse(dt1);
		p1=new Person(id1,nm1,location1,date1);} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Enter details of 2nd person: ");
		System.out.println("enter id");
		int id2=sc.nextInt();
		System.out.println("enter name");
		String nm2=sc.next();
		System.out.println("enter location-city");
		String location2= sc.next();
		System.out.println("enter date");
		String dt2=sc.next();
		Date date2=null;
		try {
			date2=sdf.parse(dt2);
		p2=new Person(id2,nm2,location2,date2);

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		personStore.addTwoPersons(p1,p2);
		
		
	}
	@Override
	public List<Person> findByCity(String city) {
		List<Person> plist=personStore.getPersonsByCity(city);
		//plist.stream().forEach(System.out::println);
		return plist;
	}
	@Override
	public void closeConnection() {
		personStore.closeConnection();
		
	}

}

/* private acceptProduct() //private for service
 * {System.out.println("enter details of person to be updated: ");
		System.out.println("enter id");
		int id=sc.nextInt();
		System.out.println("enter name");
		String nm=sc.next();
		System.out.println("enter location-city");
		String location= sc.next();
		System.out.println("enter date");
		String dt=sc.next();
		Date date=null;
		try {
			date=sdf.parse(dt);
		Person p=new Person(id,nm,location,date);
		return p;
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	Product p=acceptProduct();
 personStore.addProduct(p);
 * 
 * public void addMany(){
 * Scanner sc=new Scanner(System.in);
 * List<Product> plist=new ArrayList<>();
 * String ans="n";
 * 
 * do{
 * Product p=acceptProduct();
 * plist.add(p);
 * System.out.println("continue(y/n)");
 * ans=sc.next();
 * }while(ans.equals("y"));
 * personStore.saveAll(plist)*/


