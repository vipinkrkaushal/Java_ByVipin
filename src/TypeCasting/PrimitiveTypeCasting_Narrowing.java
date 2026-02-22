package TypeCasting;

public class PrimitiveTypeCasting_Narrowing {

	//When one bigger primitive data is converted into smaller primitive data then it is called narrowing and here chances of
	//data loss is there
	
	public static void main(String[]args) {
		//convert int to char
		
		int a=64;
		char c=(char)a;
		System.out.println(c);
		
		//convert double into int
		
		double d=10;
		int i=(int)d;
		System.out.println(i);
		
		
		/*
		 * commentline : These are used to write important msg in the program,what ever is inside comment line will ignore by
		 * complier
		 * types of command line
		 * 1.single line comment
		 * 2.multiline comment
		 */
		
		
	}
}
