package AccessorMutatorMethods;

public class VehicleDriver {

	public static void main(String []args) {
		
		Vehicle v=new Vehicle();
		
		//v.setDetails("TATA", 15000, "Blue");
		v.getDetails();
		System.out.println(v.getDetails());
	}
}
