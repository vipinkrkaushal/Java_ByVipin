package Variable_Local_Static_NonStatic;

public class StaticNonStaticVariable {
	
	static String name="Vipin";
	int number=20;

	public static void main(String[]args) {
		
		System.out.println(name);
		System.out.println(StaticNonStaticVariable.name);
		
		//System.out.println(number);
		StaticNonStaticVariable a= new StaticNonStaticVariable();
		
		System.out.println(a.number);
	}

}
