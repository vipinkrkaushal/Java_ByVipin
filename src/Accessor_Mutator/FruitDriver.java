package Accessor_Mutator;

public class FruitDriver {

	public static void main(String[]args) {
		
		Fruit fruit=new Fruit();
		
		//Calling method to set details of fruit
		fruit.setFruitDetail("Mango", 70, "Adani");
		
		//using accessor to access the details of fruit
		System.out.println(fruit.getFruitDetails());
	}
}
