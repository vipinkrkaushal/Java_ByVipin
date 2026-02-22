package Accessor_Mutator;

public class Fruit {

	String name;
	double price;
	String brand;
	
	//mutator
	public void setFruitDetail(String name,double price, String brand) {
		
		this.name=name;
		this.price=price;
		this.brand=brand;
		
	}
	
	//accessor
	public String getFruitDetails() {
		
		return "Name of fruit is: "+name+"\nPrice of Fruit is: "+price+"\nBrand of Fruit is :"+brand;
	}
}
