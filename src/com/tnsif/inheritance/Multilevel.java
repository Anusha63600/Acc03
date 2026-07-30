package com.tnsif.inheritance;
class Animal{
	void eat() {
		System.out.println("Animal eat food");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("dog bark");
	}
}
class Puppy extends Dog{
	void play() {
		System.out.println("puppy plays");
	}
}


public class Multilevel {
	public static void main(String[] args) {
		Puppy p=new Puppy();
		p.bark();
		p.eat();
		p.play();
	}

}
