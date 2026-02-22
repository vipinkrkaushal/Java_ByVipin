package Accessor_Mutator;

public class Product {

	String name;
	double price;
	String color;
	double weight;
	
	//Mutator
	public void setProductDetails(String name, double price, String color, double weight){
		
		this.name=name;
		this.color=color;
		this.price=price;
		this.weight=weight;
		
		
	}
	
	//Accessor
	
	public String getProductDetails() {
		
		return "Name of product is : "+name+ "\nColor of product is :"+color+ "\n Price of product is: "+price+ "\nWeight of product is: "+weight;
	}
}
