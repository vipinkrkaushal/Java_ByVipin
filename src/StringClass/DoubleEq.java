package StringClass;

public class DoubleEq {

	
	
	 public static void main(String[]args) {
		
		// using == relational operator
			
			String s11="Sample3";
			String s12="Sample2";
			String s13=new String ("Sample3").intern();
			String s14=new String ("Sample3");
			
			String s15=s14;
			int a=10;
			int b=11;
			int c=10;
			
			
			// now using == we will check the results
//		 System.out.println(a==b);
//		 
//		 System.out.println(a==c);
//		 
//		 System.out.println(s11==s12);
//		 
//		 System.out.println(s13==s14);
//		 
//		 System.out.println(s14==s15);
//		 //System.out.println();
		 
		 System.out.println(s11.equals(s12));
		 System.out.println(s13.equals(s14));
		 System.out.println(s11==s13);
		 
		 
		 
	 }
	 
	
}
