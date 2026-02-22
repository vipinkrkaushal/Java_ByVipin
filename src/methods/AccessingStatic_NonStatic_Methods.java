package methods;

import ReturnUsingFlowControlMethods.OddNumber;
import ReturnUsingFlowControlMethods.R1;

public class AccessingStatic_NonStatic_Methods {

	
	public static void main(String []args) {
		
		System.out.println("Accessing static methods from different classes using class reference");
		
		OddNumber.checkNumber(0);
		R1.method1();
		Methods.infra();
		Methods.test();
			System.out.println(returnStatementInMethod.name);
			checkMethodAccessibility();
			AccessingStatic_NonStatic_Methods.checkMethodAccessibility();
	}
	
	public static void checkMethodAccessibility() {
		
		System.out.println("Static method accessed in same class");
	}
	
	
}
