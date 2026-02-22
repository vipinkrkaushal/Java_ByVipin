package Accessor_Mutator;

public class ProductDriver {

	public static void main(String[]args) {
		
		Product p= new Product();
		p.setProductDetails("Laptop", 1000.50, "Black", 20.5);
		
		System.out.println(p.getProductDetails());
	}
}
