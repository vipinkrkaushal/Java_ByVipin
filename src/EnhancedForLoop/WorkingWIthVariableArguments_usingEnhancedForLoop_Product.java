package EnhancedForLoop;

import java.util.Scanner;

public class WorkingWIthVariableArguments_usingEnhancedForLoop_Product {

	
	public static void prod(int...a) {
		
		int prod=1;
		
		for(int b:a)
			prod *=b;
		
		System.out.println("Product of given numbers is: " + prod);
	}
	
	public static void main(String[] args) {

		prod(2,2,2,2);
		System.out.println(Math.divideExact(4,4));
	}
}
