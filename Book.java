package com.javaintro;

public class Book {
   Integer BookId;
   String Title;
   String Author;
   Double Price;
   Double Discount;
   Double Total;
	public static void main(String[] args) {
    Book b1 = new Book();
    b1.BookId=1;
    b1.Title="storybook";
    b1.Author="kavya";
    b1.Price=500.0;
    b1.Discount=500*0.10;
    
    b1.Total=b1.Price-b1.Discount;
    System.out.println("Discount="+b1.Discount);
    System.out.println("Total="+b1.Total);
    
    System.out.println("************");
    Book b2 = new Book();
    b2.BookId=2;
    b2.Title="storybook1";
    b2.Author="kavyasree";
    b2.Price=500.0;
    b2.Discount=500*0.20;
    
    b2.Total=b2.Price-b2.Discount;
    System.out.println("Discount="+b2.Discount);
    System.out.println("Total="+b2.Total);
	}

}
