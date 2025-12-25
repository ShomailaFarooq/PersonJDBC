package com.demo.service;

import java.sql.SQLException;
import java.util.List;

import com.demo.beans.Person;
import com.demo.exceptions.PersonAlreadyExistsException;
import com.demo.exceptions.PersonsNotAddedException;

public interface PersonService {

	void addPerson() throws PersonAlreadyExistsException, SQLException;

	void updateProduct();

	void findAll();

	void addTwo() throws PersonsNotAddedException, SQLException;

	List<Person> findByCity(String city);

	void closeConnection();

}
