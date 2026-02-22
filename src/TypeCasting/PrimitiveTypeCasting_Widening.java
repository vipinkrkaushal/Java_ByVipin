package TypeCasting;

public class PrimitiveTypeCasting_Widening {

	public static void main (String[]args) {
		//convert int to double
		
		int x=8;
		double y=x;
		System.out.println(y);
		
		//convert char to int
		
		char c= '@';
		int e= c;
		System.out.println(c);
		
		//convert int to long
		
		int a=10;
		long l=a;
		System.out.println(l);
		
		//When smaller primitive type data is convert into bigger primitive type data then it is called widening
		//In widening there will be no data loss, so it is achieved by compiler easily
		
	}
}
