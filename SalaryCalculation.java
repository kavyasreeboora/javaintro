package com.javaintro;

public class SalaryCalculation {
    String EmployeeName="kavya";
    Integer Salary=5000;
    Double PF=0.08;
    Double GST=0.06;
    Double DA=0.03;
    
    Double pfsal=Salary*PF;
    Double gstsal=Salary*GST;
    Double dasal=Salary*DA;
    Double total=Salary+dasal-pfsal-gstsal;
//    Double total=((Salary+dasal)-(pfsal+gstsal));
    {
    	System.out.println(pfsal);
    	System.out.println(gstsal);
    	System.out.println(dasal);
    	System.out.println(total);
    	
    	
    }
    
	public static void main(String[] args) {
    SalaryCalculation s1=new SalaryCalculation();
	}
}
