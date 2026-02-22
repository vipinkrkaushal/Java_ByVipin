package ReverseString;

public class ReverseEachWord {

	public static void main(String[]args) {
		
		String name1="My name is vipin";
		
		String[] words=name1.split(" ");
		String result="";
		
		//enhanced for loop
		
		for(String word: words) {
			String rev="";
			
			for(int i=0;i<word.length();i++) {
				rev=word.charAt(i)+rev;
			}
			result=result+rev+" ";
		}
		System.out.println(result.trim()); //trim method removes extra space
		
	
	
	}
}
