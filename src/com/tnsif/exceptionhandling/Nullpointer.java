package com.tnsif.exceptionhandling;

public class Nullpointer {
	public static void main(String[] args) {
		String customer=null;
		try{
		System.out.println(customer.length());
		}
		catch(NullPointerException e) {
			System.out.println(e);
		}
	}

}
