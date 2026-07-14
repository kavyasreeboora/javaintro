package com.javaintro;

public class TestDemo1 {

	//String name = "kavya";

	 
	public static void main(String[] args) {
	System.out.println("main method");
	TestDemo1 t = new TestDemo1();
	t.b();
	t.a();
	}
	

	public void a() {
		System.out.println("static1");
	
	}
	public  void b() {
		System.out.println("static2");
		c();
//		TestDemo1 t = new TestDemo1();
//		System.out.println("g");
	}
public static void c() {
		System.out.println("instance1");
		d();
	}
	public static void d() {
		System.out.println("instance2");
		
	}
	}
	