package ReturnUsingFlowControlMethods;

import java.util.Scanner;

public class OddNumber {

	public static void checkNumber(int n) {
		
		if(n%2==0) {
			
			System.out.println("Number given is a EVEN NUMBER");
			return;
		}
		else
			System.out.println("Number given is a ODD NUMBER");
	}
	
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number for which you need to check if its EVEN or ODD");
		int n=sc.nextInt();
		
		checkNumber(n);
		
		
	}
}
