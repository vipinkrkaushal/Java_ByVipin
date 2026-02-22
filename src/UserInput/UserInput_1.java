package UserInput;

import java.util.Scanner;

public class UserInput_1 {

	public static void main(String [] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name of user");
		String name=sc.nextLine();
		System.out.println("Enter age of user :");
		int age=sc.nextInt();
		
		System.out.println("name is : "+ name);
		System.out.println("age is \'"+ age);
	}
}
