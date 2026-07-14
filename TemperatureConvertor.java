package com.javaintro;

public class TemperatureConvertor {
	static double cel;
	static double f;
	static double c;
   public static void main(String[] args) {
	   
	   TemperatureConvertor t1 = new TemperatureConvertor();
	    cel=30;
	    f=((cel*9/5)+32);
	    c=((f-32)*5/9);
	    t1.temp();
	   }
	   void temp() {
		   System.out.println(f);
		   System.out.println(c);
	   }
   }

