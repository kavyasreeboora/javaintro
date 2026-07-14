package com.javaintro;

public class Cricket {
//	instance data we can access by object reference
	  String Name;
	  int JerseyNo;
	  int Age;
	 static String Board="Bcci";
	  
//	  this are the static data we can access directly
   
	public static void main(String[] args) {
		
		Cricket x = new Cricket();
		x.Name="Virat Kohli";
		x.JerseyNo=18;
		x.Age=37;
		System.out.println("Name="+x.Name);
		System.out.println("JerseyNo="+x.JerseyNo);
		System.out.println("Age="+x.Age);
		System.out.println("Board="+Board);
		
		Cricket y = new Cricket();
		y.Name="Rohit Sharma";
		y.JerseyNo=45;
		y.Age=38;
		System.out.println("Name="+y.Name);
		System.out.println("JerseyNo="+y.JerseyNo);
		System.out.println("Age="+y.Age);
		System.out.println("Board="+Board);
		
		Cricket z = new Cricket();
		z.Name="Hardik Pandya";
		z.JerseyNo=33;
		z.Age=32;
		System.out.println("Name="+z.Name);
		System.out.println("JerseyNo="+z.JerseyNo);
		System.out.println("Age="+z.Age);
		System.out.println("Board="+Board);
		
		Cricket a = new Cricket();
		a.Name="Rishabh Pant";
		a.JerseyNo=17;
		a.Age=28;
		System.out.println("Name="+a.Name);
		System.out.println("JerseyNo="+a.JerseyNo);
		System.out.println("Age="+a.Age);
		System.out.println("Board="+Board);
		
		Cricket b = new Cricket();
		b.Name="Shubman Gill";
		b.JerseyNo=77;
		b.Age=26;
		System.out.println("Name="+b.Name);
		System.out.println("JerseyNo="+b.JerseyNo);
		System.out.println("Age="+b.Age);
		System.out.println("Board="+Board);
		
    
	}

}
