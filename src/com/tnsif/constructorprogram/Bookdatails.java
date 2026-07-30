package com.tnsif.constructorprogram;

public class Bookdatails {
	
	Bookdatails(){
		System.out.println("welcome java");
	}
	Bookdatails(int i,String n){
		System.out.println("hi");
	}
	Bookdatails(int i){
		System.out.println("good");
	}
	Bookdatails(int i,float n){
		System.out.println("hello world");
	}
public static void main(String[] args) {
	Bookdatails b1=new Bookdatails();
	Bookdatails b2=new Bookdatails(1,"anusha");
	Bookdatails b3=new Bookdatails(2);
	Bookdatails b4=new Bookdatails(1,2.5f);
}	

}
