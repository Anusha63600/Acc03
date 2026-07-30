package com.tnsif.exceptionhandling;
//without exception
public class Finaldemo {
	public static void main(String[] args) {
		try {
			System.out.println("welcome to java");
			System.out.println(10/0);
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("very good");
		}
	}

}
