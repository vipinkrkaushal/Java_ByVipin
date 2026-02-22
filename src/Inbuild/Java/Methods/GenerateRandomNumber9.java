package Inbuild.Java.Methods;

import java.util.Random;

public class GenerateRandomNumber9 {

	// generate random number between 10 to 70
	
	public static void main(String []args) {
		
		Random random=new Random();
		
		int number9=10+ random.nextInt(61);
		System.out.println(number9);
	}
}
