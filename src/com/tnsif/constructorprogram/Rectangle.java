package com.tnsif.constructorprogram;


class Demo{
	int length;
	int Breadth;
	
Demo(int length,int Breadth){
	this.length=length;
	this.Breadth=Breadth;
}
void Area() {
	System.out.println("area "+(length*Breadth));
}
	
}

public class Rectangle {
	public static void main(String[] args) {
		Demo d1=new Demo(5,10);
		d1.Area();
	}

}
