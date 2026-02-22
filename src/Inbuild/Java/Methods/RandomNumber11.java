package Inbuild.Java.Methods;

import java.util.Random;

public class RandomNumber11 {

	
	// generate random number between 50-87
	
	public static void main(String[]args) {
		
		//import random class as we want random numbers
		// random class is in util package 
		
		Random ran=new Random();
		int rn=50+ran.nextInt(38);
		System.out.print("random number between 50-87 is : ");
		System.out.println(rn);
	}
}
