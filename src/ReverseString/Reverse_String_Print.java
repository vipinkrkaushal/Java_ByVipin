package ReverseString;

public class Reverse_String_Print {

	
	
	public  String reverse(String s) {
		String rev="";
		System.out.println(s.length());
		
		for(int i=0;i<s.length();i++) {
			
			rev=s.charAt(i)+rev;
		}
		
		
		return rev;
	}
}
