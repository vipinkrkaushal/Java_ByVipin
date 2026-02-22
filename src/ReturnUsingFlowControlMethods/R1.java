package ReturnUsingFlowControlMethods;

public class R1 {

	static int a=5;
	public static int method1() {
		
		if(a==6) {
			
			System.out.println("condition1_pass");
			return 5;
		}
		else
		System.out.println("condition1_False");
		
		return 10;
	}
	
	public static void main (String[]args) {
		
		method1();
		
	}
	
}
