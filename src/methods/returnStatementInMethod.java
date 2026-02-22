package methods;

import java.lang.reflect.Method;

public class returnStatementInMethod {
	
	static String name="Name";
	
	public static int sum() {
		
		int a=10;
		int b=10;
		int c=(a+b);
		
		return c;
	}

	public static void main(String[]args) {
		
		System.out.println(Methods.infra());
		System.out.println(sum());
		
	
		
	}
}
