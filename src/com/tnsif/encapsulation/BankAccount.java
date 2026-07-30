package com.tnsif.encapsulation;

public class BankAccount {
	
	private String accountHolder;
	private double balance;
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		balance=balance+amount;
	}
	public void withdraw(double amount) {
		if(amount<=balance) {
			balance=balance-amount;
		}
		else {
			System.out.println("insufficient balance");
		}
	}

}
