package com.javaintro;

public class Pencil {
    static int UserAmount=100;
  
    int PencilAmount;
    int EraserAmount;
    int GeometryBox;
   
	public static void main(String[] args) {
		Pencil p =new Pencil();
		p.PencilAmount=5;
	   int afterpencil=UserAmount-p.PencilAmount;
	   System.out.println(afterpencil);
	   Pencil p1 =new Pencil();
		p1.EraserAmount=5;
		int aftereraiser=afterpencil-p1.EraserAmount;
		System.out.println(aftereraiser);
		Pencil p2 =new Pencil();
		p2.GeometryBox=50;
		System.out.println(aftereraiser-p2.GeometryBox);
	}
}
