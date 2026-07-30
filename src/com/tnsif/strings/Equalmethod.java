package com.tnsif.strings;

public class Equalmethod {
	public static void main(String[] args) {
		String Storedname="anusha";
		String entername1="anusha";
		String entername2=new String("anusha");
	    String entername3="jaggu";
		
		String entername4="ANUSHA";
		
		System.out.println(Storedname.equals(entername1));
		System.out.println(Storedname.equals(entername2));
		System.out.println(Storedname.equals(entername3));
		System.out.println(Storedname.equalsIgnoreCase(entername4));
		System.out.println(Storedname.equalsIgnoreCase(entername3));
}
}
