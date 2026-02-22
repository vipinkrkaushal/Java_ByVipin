package ReverseString;

public class R1 {

	//Write a program to reverse the string
	
	// create a method whic will reverse the string
	
	public String r2(String s) {
		
		//store the reverse string
	
		String reve="";
		
				for(int i=0;i<s.length();i++) {
					reve=s.charAt(i)+reve;
				}
		return reve;
		
	}
}
