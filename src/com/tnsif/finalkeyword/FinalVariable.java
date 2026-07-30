package com.tnsif.finalkeyword;

public final class FinalVariable{  //cant inherit
	final int a=10; //final variable u cant change value
	final void display() { //you cant override
		System.out.println("welcome");
	}
	public static void main(String[] args) {
		
		FinalVariable obj=new Finalvariable();
		obj.display();
		
		
	}
}

