package VariableShadowing;

public class Employee {

	static String companyName="ABC";
	static int n=10;
	int y= 20;
	
	public static void test() {
		int n=44;
		
		System.out.println(n);
		System.out.println(Employee.n);
		
	}
}
