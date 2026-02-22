package Inbuild.Java.Methods;

import java.util.Random;

public class GenerateRandomNumberInARange {

	
	//generate random number between 20 to 50
	
	public static void main (String[]args) {
		
		Random r8=new Random();
		int randomNumberBetween= 20+r8.nextInt(50-30);
		System.out.println(randomNumberBetween);
		
	}
}
