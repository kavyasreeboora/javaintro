package com.javaintro;

public class Student1 {
     String Studentname;
     int Studentid;
     int Studentage;
     char Studentgender;
     static int Mathsmarks;
     static int Sciencemarks;
     static int Englishmarks;
	  static int sum;
     int average;
	public static void main(String[] args) {
     System.out.println("************Student1************");
     Student1 s1 = new Student1();
     s1.Studentname="kavya";
     s1.Studentid=1;
     s1.Studentage=20;
     s1.Studentgender='F';
     s1.Mathsmarks=90;
     s1.Sciencemarks=95;
     s1.Englishmarks=99;
     s1.sum=Mathsmarks+Sciencemarks+Englishmarks;
     s1.average=sum/3;
    s1.StudentInfo();
     
     System.out.println("**************Student2*************");
     Student1 s2 = new Student1();
     s2.Studentname="karthik";
     s2.Studentid=2;
     s2.Studentage=19;
     s2.Studentgender='M';
     s2.Mathsmarks=80;
     s2.Sciencemarks=85;
     s2.Englishmarks=90;
     s2.sum=Mathsmarks+Sciencemarks+Englishmarks;
     s2.average=sum/3;
     s2.StudentInfo();
	}
   void StudentInfo() {
	   System.out.println("Name="+Studentname);
	     System.out.println("Id="+Studentid);
	     System.out.println("Age="+Studentage);
	     System.out.println("Gender="+Studentgender);
	     System.out.println("Mathsmarks="+Mathsmarks);
	     System.out.println("Sciencemarks="+Sciencemarks);
	     System.out.println("Englishmarks="+Englishmarks);
	     System.out.println("Sum="+sum);
	     System.out.println("Average="+average);
   }
   }
