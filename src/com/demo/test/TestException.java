package com.demo.test;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestException {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
	   // while(true) //infinite loop to handle exception and 
	    	        //not stop execution right after displaying msg
		for(int i=0;i<3;i++) //finite attempts
	    {
		try {
		System.out.println("enter number");
		int num=sc.nextInt();
	    System.out.println("The number you entered: "+num);
	    break;
		}
		catch(InputMismatchException e) {
			System.out.println("Please enter number"); //just showing message and stopping the code 
			  sc.next();                                        //is only checking exception not handling it
		}
		catch(ArithmeticException e) {
			System.out.println("Please enter number");
			}
		finally {
			System.out.println("finally"); //put if else if you wnat this msg to be displayed only once
		}
	}
}
}
