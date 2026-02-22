package EnhancedForLoop;

public class WorkingWithVariableArguments_UsingEnhancedForLoop {

	public static void add(int...a) {
		double sum=0;
		
		for(double n:a) {
			sum+=n;
		}
		System.out.println("Sum is:"+sum);
		
		
	}
	public static void main(String []args) {
		
		add(10,10,20,30,30);
	}
}
