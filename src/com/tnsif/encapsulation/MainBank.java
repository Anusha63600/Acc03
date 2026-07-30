package com.tnsif.encapsulation;

public class MainBank {
	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.setAccountHolder("Anusha");
		b.deposit(10000);
		b.withdraw(12500);
		
		System.out.println("account holder:"+b.getAccountHolder());
		System.out.println("balance:"+ b.getBalance());
	}

}
