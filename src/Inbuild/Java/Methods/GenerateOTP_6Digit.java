package Inbuild.Java.Methods;

import java.util.Random;

public class GenerateOTP_6Digit {

	
	public static void main(String[]args) {
		
		//create random class object
		Random r6=new Random();
		System.out.println("6 DIGIT OTP IS :" );
		
		//generating random 6 digit otp
		//nextInt(900000) → 0 to 899999
//
//		Add 100000 → 100000 to 999999
//		✔ Always 6 digits
		
		int otp = 100000 + r6.nextInt(900000);

        System.out.println("6 DIGIT OTP IS: " + otp);
	}
}
