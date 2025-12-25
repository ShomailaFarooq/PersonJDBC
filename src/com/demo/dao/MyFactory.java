package com.demo.dao;

public class MyFactory {

	public static PersonStore getPersonStore() {
		return new PersonStoreImpl();
	
	}

}
