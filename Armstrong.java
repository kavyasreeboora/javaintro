package com.javaintro;
import java.util.Scanner;

public class Armstrong {
	int n=12;
	int r=2;
	int rev=432;
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;

        while(n > 0){
            int r = n % 10;     
            rev = rev * 10 + r; 
            n = n / 10;         
        }

        System.out.println("Reversed Number: " + rev);
    }
}
				