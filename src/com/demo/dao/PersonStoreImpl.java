package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Person;
import com.demo.exceptions.PersonAlreadyExistsException;
import com.demo.exceptions.PersonsNotAddedException;



public class PersonStoreImpl implements PersonStore {
	private static Connection conn;
	private static PreparedStatement inspr,pupdate,prodall,pgetByCity;
	
	static {
		try {
			conn=DBUtil.getMyConnection();
			
			inspr=conn.prepareStatement("insert into person values(?,?,?,?)");
			prodall=conn.prepareStatement("select * from person");
			pupdate=conn.prepareStatement("update person set name= ?, location= ? where id = ?");
			pgetByCity=conn.prepareStatement("select * from person where location= ?");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

	//adding a person into table
	@Override
	public void addProduct(Person p) throws PersonAlreadyExistsException {
		
			try {
				inspr.setInt(1,p.getId());
				inspr.setString(2,p.getName());
				inspr.setString(3,p.getLocation());
				java.sql.Date sdat=new java.sql.Date(p.getDob().getTime());
				inspr.setDate(4,sdat );
				int num=inspr.executeUpdate();
				if(num>0) {
					System.out.println("added successfully");
				}
			} catch (SQLException e) {
				throw new PersonAlreadyExistsException("Person Already Exists");}
				
}
	
		


	// to display all persons in table
	@Override
	public List<Person> getAllPersons() {
		try {
			List<Person> plist=new ArrayList<>();
			ResultSet rs=prodall.executeQuery();
			while(rs.next()) {
				plist.add(new Person(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4)));
			}
			return plist;
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return null;
	}
	
	//to update query
	@Override
	public void updatePerson(Person p) {
		try {
			pupdate.setString(1,p.getName());
			pupdate.setString(2,p.getLocation());
			pupdate.setInt(3,p.getId());
			int num=pupdate.executeUpdate();
			if(num>0) {
				System.out.println("updated successfully!");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	//display by city	
	@Override
	public List<Person> getPersonsByCity(String city) {
		List<Person> plist=new ArrayList<>();
		try {
			pgetByCity.setString(1, city);
			ResultSet rs=pgetByCity.executeQuery();
			while(rs.next()) {
				plist.add(new Person(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4)));
			}
			if(plist.size()>0)
			   return plist;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}
		
//adding two persons
	@Override
	public void addTwoPersons(Person p1, Person p2) throws PersonsNotAddedException, SQLException {
		int cnt=0;
		try {
			conn.setAutoCommit(false);
			inspr.setInt(1,p1.getId());
			inspr.setString(2,p1.getName());
			inspr.setString(3,p1.getLocation());
			java.sql.Date sdat1=new java.sql.Date(p1.getDob().getTime());
			inspr.setDate(4,sdat1 );
			//int num1=inspr.executeUpdate();
			inspr.addBatch();
		}catch()
			inspr.setInt(1,p2.getId());
			inspr.setString(2,p2.getName());
			inspr.setString(3,p2.getLocation());
			java.sql.Date sdat2=new java.sql.Date(p2.getDob().getTime());
			inspr.setDate(4,sdat2 );
			inspr.addBatch();
			//int num2=inspr.executeUpdate();
			int[] numarr=new int[2];
			numarr=inspr.executeBatch();
			//if(num1>0 && num2>0)
			int i=0;
			while(numarr[i]>0){i++;}
			if(i==2)
			{conn.commit();}
			else{
			conn.rollback();
			throw new PersonsNotAddedException("Persons Not Added");
			}
	}}

	@Override
	public void closeConnection() {
		DBUtil.closeMyConnection();
	}

}


	
				/*{System.out.println("Both persons added successfully");
			try {
				conn.commit();
			} catch (SQLException e) {
				e.printStackTrace();
			}
				}
			else {
		    throw new PersonsNotAddedException("Persons Not Added");}
	}

	

	

/*
 * public void saveAll(List<Product> plist)
 * {
 * int cnt=0;
 * SavePoint[] sarr=new SavePoint[plist.size()];
 * for(Product p:plist)
 * try{
 *          inspr.setInt(1,p.getId());
			inspr.setString(2,p.getName());
			inspr.setString(3,p.getLocation());
			java.sql.Date sdat=new java.sql.Date(p.getDob().getTime());
			inspr.setDate(4,sdat );
			inspr.addBatch();
			conn.setSavePoint("s"+cnt);
			cnt++;
			catch(SQLException e) {
			e.printStackTrace();
			}
			try{
			int[] numarr=new int[plist.size()];
			numarr=inspr.executeBatch();
			int i=0;
			while(numarr[i]>0){i++;} //ith position object is not inserted then savepoint is i-1;
			int n=i-1;
			if(i==plist.size())
			{conn.commit();}
			else{
			conn.rollback(sarr[i-1]); }
			
			}catch(SQLException e){
			//e.printStackTrace();
			 * throw new PersonsNotAddedException("Persons not added");}
			 * 
			 * insert
			 * s1
			 * insert
			 * s2
			 * insert
			 * s3
			 * rollback s2;
 * */      
