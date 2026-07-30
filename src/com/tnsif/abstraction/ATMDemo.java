package com.tnsif.abstraction;
// demo for abstraction 

abstract class ATM{  // abstract class
	//abstract methods	
	abstract void withdraw();
	
	abstract void deposit();
	
	//Concrete methods
	void display() {
		System.out.println("wlecome to SBI ATM");
	}
}
class SBIATM extends ATM{
	@Override
	void withdraw() {
		System.out.println("MOney withdraw successfully");
	}

	@Override
	void deposit() {
		System.out.println("money deposit successfully");		
	}
}
public class ATMDemo {
public static void main(String[] args) {
	SBIATM s=new SBIATM();
	
	s.deposit();
	s.withdraw();
	s.display();
}
}
