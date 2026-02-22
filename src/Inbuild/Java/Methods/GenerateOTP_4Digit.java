package Inbuild.Java.Methods;

import java.util.Random;

public class GenerateOTP_4Digit {

	//generate 4 digit otp
	
	public static void main(String[]args) {
		
		Random r5=new Random();
		System.out.println(r5.nextInt(1000,9999));
		
	}
	
	
}
