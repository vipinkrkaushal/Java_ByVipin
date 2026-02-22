package methods;

public class Methods {

	public static void test() {
		System.out.println("Test method execution complete");
	}
	
	public static String infra() {
		
		System.out.println("Infra method execution complete");
		String name= "infraMethod_returning_String";
		
		return name;
	}
	
	public static void main(String [] args) {
		
		test();
		infra();
		recurrsionMethod();
		stackOverFlowError();
		
	}
	
	public static void recurrsionMethod() {
		
		System.out.println("Recursion Method execution complete");
	}
	
	public static void stackOverFlowError() {
		// recursion occurs because method calls itself and stack gets full
		//stackOverFlowError();
	}
}
