package com.tnsif.inheritance;
class Bank{
	void bankname(){
		System.out.println("ABC Bank");
	}
}
class SavingBank extends Bank{
	void interest() {
		System.out.println("saving account gives interest");
	}
}
class CurrentAccount extends Bank{
	void overdraft() {
		System.out.println("current accout provides overdraft");
	}
}

public class Hierarchical {
public static void main(String[] args) {
	SavingBank s=new SavingBank();
	s.interest();
	s.bankname();
	
	CurrentAccount c=new CurrentAccount();
	c.overdraft();
	c.bankname();
	
}
}
