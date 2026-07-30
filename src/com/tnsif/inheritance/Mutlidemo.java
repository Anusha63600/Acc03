package com.tnsif.inheritance;

class Home{
	void mom() {
		System.out.println("mom is there at home");
	}
}
class Office extends Home{
	void dad() {
		System.out.println("dad is there in office");
	}
}
class College extends Office{
	void child() {
		System.out.println("child id there in college");
	}
}

public class Mutlidemo {
	public static void main(String[] args) {
		College c=new College();
		c.mom();
		c.dad();
		c.child();
	}

}
