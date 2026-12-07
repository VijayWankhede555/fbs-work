package p3;

import p1.Employee;
import p2.Admin;
import p2.Hr;
import p2.SalesManager;

public class Test {

	public static void main(String[] args) {
		Employee []arr=new Employee[3];
		arr[0]=new Admin(1,"shubham",30000,10000);
		arr[1]=new Hr(1,"tejas",45000,28000);
		arr[2]=new SalesManager(1,"balaji",50000,15000,10);
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]+"\n");
		}
	}

}
