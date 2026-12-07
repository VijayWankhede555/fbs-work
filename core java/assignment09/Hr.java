package p2;

import p1.Employee;

public class Hr extends Employee {
	double commision;

	public Hr() {
		super();
		this.commision=00;
	}

	public Hr(int id, String name, double salary,double commision) {
		super(id, name, salary);
		this.commision=commision;
	}

	public double getCommision() {
		return commision;
	}

	public void setCommision(double commision) {
		this.commision = commision;
	}
	
	public double calsal()
	{
		return 00;
	}
	public String toString()
	{
		return super.toString()+"\n"+"Total: "+this.commision;
	}

}

