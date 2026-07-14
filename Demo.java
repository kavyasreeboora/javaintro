package com.javaintro;

public class Demo {
	static Demo d = new Demo();
 void main(String[] args) {
System.out.println("main method");
Demo d = new Demo();
	}
	{
		
		System.out.println("instance block1");
	}
	
	static {
		System.out.println("static block");
	}
	{
		System.out.println("instance block2");
	}

	
}
