package com.tnsif.scannerclassprograms;

import java.util.Scanner;

public class Product {
	int productid;
	String pname;
	double price;
	
	void display() {
		System.out.println("enter the id:"+ productid);
		System.out.println("enter the pname:"+ pname);
		System.out.println("enter the price:"+ price);	
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Product p=new Product();
		
		System.out.println("enter the id");
		p.productid=sc.nextInt();
		
		System.out.println("enter the name");
		p.pname=sc.next();
		
		System.out.println("enter the price");
		p.price=sc.nextInt();
	}

}
