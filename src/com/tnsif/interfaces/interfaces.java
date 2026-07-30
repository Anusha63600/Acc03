package com.tnsif.interfaces;
class SmartLight implements SmartDevice {

	@Override
	public void turnOn() {
		System.out.println("smart light on");
		
	}

	@Override
	public void turnOFF() {
		System.out.println("smart light off");
		
	}

	@Override
	public void getStatus() {
		System.out.println("smart light is standy mood");
		
	}
	
}
public class interfaces{
	public static void main(String[] args) {
		SmartLight d=new SmartLight();
		d.turnOn();
		d.turnOFF();
		d.getStatus();
	}
}