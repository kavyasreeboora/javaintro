package com.javaintro;

public class StateBank {
	static int a=123450;
	static int count=0;
	{
		a++;
		count++;
	}
	static 
     String Username;
     int PhoneNo;
    static int Balance=500;
     int AccountNo;
	public static void main(String[] args) {
	System.out.println("*****customer1*****");
    StateBank s1=new StateBank();
    s1.Username="kavya";
    s1.PhoneNo=1234567891;
    s1.AccountNo=123450;
    System.out.println("Seial no="+a);
    System.out.println("Name="+s1.Username);
    System.out.println("PhoneNo="+s1.PhoneNo);
    System.out.println("Balance="+s1.Balance);
    System.out.println(s1.AccountNo);
   
    System.out.println("*****customer2*****");
    StateBank s2=new StateBank();
    s2.Username="Nikki";
    s2.PhoneNo=1234567892;
    s2.AccountNo=123450;
    System.out.println("Seial no="+a);
    System.out.println("Name="+s2.Username);
    System.out.println("PhoneNo="+s2.PhoneNo);
    System.out.println("Balance="+s2.Balance);
    System.out.println(s2.AccountNo);
    System.out.println("*****customer3*****");
    StateBank s3=new StateBank();
    s3.Username="Sweety";
    s3.PhoneNo=1234567893;
    s3.AccountNo=123450;
    System.out.println("Seial no="+a);
    System.out.println("Name="+s3.Username);
    System.out.println("PhoneNo="+s3.PhoneNo);
    System.out.println("Balance="+s3.Balance);
    System.out.println(s3.AccountNo);
    System.out.println("*****customer4*****");
    StateBank s4=new StateBank();
    s4.Username="kalki";
    s4.PhoneNo=1234567894;
    s4.AccountNo=123450;
    System.out.println("Seial no="+a);
    System.out.println("Name="+s4.Username);
    System.out.println("PhoneNo="+s4.PhoneNo);
    System.out.println("Balance="+s4.Balance);
    System.out.println(s4.AccountNo);
    System.out.println("*****customer5*****");
    StateBank s5=new StateBank();
    s5.Username="karthik";
    s5.PhoneNo=1234567895;
    s5.AccountNo=123450;
    System.out.println("Seial no="+a);
    System.out.println("Name="+s5.Username);
    System.out.println("PhoneNo="+s5.PhoneNo);
    System.out.println("Balance="+s5.Balance);
    System.out.println(s5.AccountNo);
    System.out.println("Count="+count);
	}
    
}
