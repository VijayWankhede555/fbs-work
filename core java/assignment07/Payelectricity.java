package assignment07;

import java.util.Scanner;

abstract class Electricitybill{
	String name;
	int unit;
	double bill;
	
	Electricitybill() {
		this.name="NA";
		this.unit=00;
		this.bill=00;
	
		
	}
	
	Electricitybill(String name,int unit,double bill){
		this.name=name;
		this.unit=unit;
		this.bill=bill;
		
	}

	String getName() {
		return name;
	}

	void setName(String name) {
		this.name = name;
	}

	int getUnit() {
		return unit;
	}

	void setUnit(int unit) {
		this.unit = unit;
	}
	double getBill()
	{
		return bill;
	}
	void setBill(double bill)
	{
		this.bill=bill;
	}
	
	
	void showusage()
	{
		System.out.println("customer Name: "+this.name);
		System.out.println("units: "+this.unit);
	}

	abstract double Calculatebill();
	
	final void genrateBill()
	{
	
		 bill=Calculatebill()*1.05+50;
		 showusage();
		 System.out.println("total Bill: "+this.bill);
		 
		  Calculatebill();
		
	}			
	
}
//abstract class end here;

class ResidentialBill extends Electricitybill{
	
	
	ResidentialBill() {
		super();
		
	}

	ResidentialBill(String name, int unit,double Bill) {
		super(name, unit,Bill);
		
	}

	double Calculatebill() {
		
		if(unit<=100 && unit>0)
		{
		   bill =unit*2.5;
			
		}
		else 
			{
			   if(unit<=300)
				{
				   bill = (100*2.5) + ((unit-100)*3.5);
				}
			   else
			   {
				   if(unit>300)
				   {
					   bill=(100*2.5) + (200*3.5) + ((unit-300)*5);
				   }
				   else
				   {
					   System.out.println("add surcharge 150...");
					   bill=bill+150;
				   }
			   }
			}
		return bill;
	}	
}
//sub class end here;

class CommercialBill extends Electricitybill{

	CommercialBill() {
		super();
	}
	

	CommercialBill(String name, int unit, double bill) {
		super(name, unit, bill);
		
	}
	
	double Calculatebill()
	{
		bill=unit*6.5;
		if(unit<200)
		{
			bill=1500;
		}
		else
		{
			if(unit>1000)
			{
				        bill = bill + (bill * 0.08);
				    
			}
		}
		
		return bill;
	}
	
}

class Electricityin{
	public static void main(String[] args)

	{
		
		Scanner sc= new Scanner(System.in);
		System.out.println("01.Residential");
		System.out.println("02.Commercial");
		System.out.println("enter your choice: ");
		int num= sc.nextInt();
		sc.nextLine();
		System.out.println("Enter name: ");
		String name = sc.nextLine();
		System.out.println("enter units: ");
		int unit = sc.nextInt();
		
		
		System.out.println(num);
		if(num==1)
		{
			ResidentialBill r1= new ResidentialBill(name,unit,0);  
		    r1.genrateBill();
		   
		}
		else
		{
			if(num==2)
			{
				CommercialBill c1=new CommercialBill(name,unit,0);
				c1.genrateBill();
			}
		}
		
	}
}















	