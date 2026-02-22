package Palindrome;

public class program3 {

	//write a java program of palindrome String and  number both
	//MADAM==MADAM
	String s5;
	int ab;
	
	public String reverseCheck(String s) {
		
		String p="";
		
		for(int i=0; i<s.length();i++) {
			
			p=s.charAt(i)+p;
		}
		
		return p;
	}
	
	
	public boolean palindrome(String p) {
		
		boolean a=p.equalsIgnoreCase(s5);
		
		return a;
	}
	
	
}
