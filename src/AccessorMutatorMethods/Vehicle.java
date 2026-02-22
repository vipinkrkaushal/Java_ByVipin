package AccessorMutatorMethods;

public class Vehicle {

	String name;
	double price;
	String color;
	
	
	public void setDetails(String name1,double price1,String color1) {
	name=name1;
	price=price1;
	color=color1;
	}
		
		
	public String getDetails() {
		
		return "Name is: "+name+"\n Price is: "+ price+"\n Color is: "+ color;
	}
}
