package com.demo.dao;

import java.sql.SQLException;
import java.util.List;

import com.demo.beans.Person;
import com.demo.exceptions.PersonAlreadyExistsException;
import com.demo.exceptions.PersonsNotAddedException;

public interface PersonStore {

	void addProduct(Person p) throws PersonAlreadyExistsException, SQLException;

	void updatePerson(Person p);

	List<Person> getAllPersons();

	void addTwoPersons(Person p1, Person p2) throws PersonsNotAddedException, SQLException;

	List<Person> getPersonsByCity(String city);

	void closeConnection();

}
/* check this code for adding multiple products
 * @Override
	public void SaveAll(List<Product> plist) {
		int cnt=0;
		Savepoint[] sarr=new Savepoint[plist.size()];
		for(Product p:plist) {
			try {
				inspr.setInt(1,p.getPid());
				inspr.setString(2,p.getPname());
				inspr.setInt(3,p.getQty());
				inspr.setDouble(4,p.getPrice());
				inspr.setString(5,p.getType());
				java.sql.Date sdat=new java.sql.Date(p.getMfg().getTime());
				inspr.setDate(6, sdat);
				inspr.setInt(7,p.getCid());
				inspr.addBatch();
				sarr[cnt]=conn.setSavepoint("s"+cnt);
				cnt++;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		try {
			int[] numarr=new int[plist.size()];
		    numarr=inspr.executeBatch();
		    int i=0;
		    while(numarr[i]>0) {
		    	i++;
		    }
		    if(i==plist.size())
		    	conn.commit();
		    else
		        conn.rollback(sarr[i-1]);
		    
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

 */