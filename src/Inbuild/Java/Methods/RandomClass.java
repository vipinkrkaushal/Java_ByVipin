package Inbuild.Java.Methods;
import java.util.Random;


public class RandomClass {

	public static void main(String[]args) {
		
		//Random class which we imported is used to generate random numbers
		
		Random r=new Random();
		int n=r.nextInt();
		int n1=r.nextInt(100);
		
		System.out.println(n);
		System.out.println(n1);	
		
		
	}
}
