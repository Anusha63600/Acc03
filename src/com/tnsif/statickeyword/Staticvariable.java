package com.tnsif.statickeyword;
class College{
	int Studentid;
	String name;
	
	static String Collegename="SIET";
	
	College(int Studentid,String name){
	this.Studentid=Studentid;
	this.name=name;
	}
	void display() {
		System.out.println("Studentid :"+ Studentid +"name :"+name +"collegename :"+Collegename);
		
	}
}
public class Staticvariable {
	public static void main(String[] args) {
		College c1=new College(1,"anusha");
		College c2=new College(2,"anu");
		College c3=new College(3,"an");
		c1.display();
		c2.display();
		c3.display();
	}

}
