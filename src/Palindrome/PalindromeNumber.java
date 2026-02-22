package Palindrome;

public class PalindromeNumber {

	public static void main(String[]args) {
	int number=121;
	int temp=number;
	int rev=0;
	
	while(number>0) {
		
		//get last digit
		
		int lastDigit= number%10;
		rev=rev*10+ lastDigit; 
		number=number/10; // remove last digit
	}
	
	if(rev==temp)
		System.out.println("Number is palindrme");
	else
		System.out.println("Number is not palindrome");
}
}
