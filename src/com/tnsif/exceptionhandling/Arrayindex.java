package com.tnsif.exceptionhandling;

public class Arrayindex {
	public static void main(String[] args) {
		String Employee[]= {"ravi","priya","kiran"};
		try {
			System.out.println(Employee[5]);
		}
		catch(ArrayIndexOutOfBoundsException b) {
			System.out.println(b);
		}
	}

}
