package com.javaintro;

public class countobjects {
String name;
static int count=0;

countobjects(){
	count++;
	
}

	public static void main(String[] args) {
    countobjects o1=new countobjects();
  
    
    countobjects o2=new countobjects();
  
    
    countobjects o3=new countobjects();
    
    System.out.println("count="+count);
	}

}
