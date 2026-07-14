package com.javaintro;

public class Student2 {
 String Name;
 int Marks1;
 int Marks2;
 int Marks3;
 int Total;
 int Average;
 
 
 Student2(String Name,int Marks1,int Marks2,int Marks3){
	 this.Name=Name;
	 this.Marks1=Marks1;
	 this.Marks2=Marks2;
	 this.Marks3=Marks3;
	 
 }
	public static void main(String[] args) {
	
    Student2 s1=new Student2("kavya",50,50,100);
    s1.stuInfo();
    s1.display();
    
    Student2 s2=new Student2("navya",50,90,100);
    s2.stuInfo();
    s2.display();
    
    Student2 s3=new Student2("bhavya",90,90,100);
    s3.stuInfo();
    s3.display();
    
	}
   
	void stuInfo() {
		System.out.println("*******Student*******");
		System.out.println("Name="+Name);
		System.out.println("Marks1="+Marks1);
		System.out.println("Marks2="+Marks2);
		System.out.println("Marks3="+Marks3);
		}
	void display() {
		System.out.println("Total="+(Total=Marks1+Marks2+Marks3));
		System.out.println("Average="+(Average=Total/3));
	}
}
