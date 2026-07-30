package com.tnsif.polymorphism;
class Payment{
	void pay() {
		System.out.println("procceing payment");
	}
}
class Creditcard extends Payment{
	@Override
	void pay() {
		System.out.println("payment done from credit card");
	}
}


public class Methodoverring {
public static void main(String[] args) {
	Creditcard c=new Creditcard();
	c.pay();
}
}
