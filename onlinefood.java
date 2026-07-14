package com.javaintro;
  import java.util.Scanner;
public class onlinefood {

	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println(finalPrice(500,2));
   System.out.println(addGST(0.05));
    sc.close();
	}
	static double finalPrice(double price,int quantity){
		double total=price*quantity;
		return total;
	}
	static double addGST(double total) {
		return total +(total*0.05);
	}
}
