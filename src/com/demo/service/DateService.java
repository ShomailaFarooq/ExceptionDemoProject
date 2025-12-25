package com.demo.service;

import java.text.ParseException;
import java.util.Scanner;

import com.demo.exception.AgeException;
import com.demo.exception.InvalidNegativeAmtException;

public class DateService {
	public static Date acceptBirthDate() throws ParseException,AgeException{
		Scanner sc=new Scanner(System.in);
				//SimpleDate;
		System.out.println("enter amount");
		int amt=sc.nextInt(); //-15 is allowed no exception is thrown so create an exception
		if(amt<0) {
			//not adding try catch here in service so that i can throw it to ui layer
			Throwable th=new Throwable("be specific with amount");
			throw new InvalidNegativeAmtException("amount cannot be negative",th);
		}
	}

}
