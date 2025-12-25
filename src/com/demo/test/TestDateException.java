package com.demo.test;

import com.demo.exception.InvalidNegativeAmtException;
import com.demo.service.DateService;

public class TestDateException {

	public static void main(String[] args) {
		System.out.println("user will enter date");
		Date gt;
		try {
			dt=DateService.acceptBirthDate();
			System.out.println(dt);
			
		}catch(InvalidNegativeAmtException e) {
			System.out.println(e.getMessage());
			System.out.println(e.getCause().getMessage());
			//e.printStackTrace());
			
		} catch(Exception e)
		{
			System.out.println("to handle unexpected exception");
		}
		
	}
}
