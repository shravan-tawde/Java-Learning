package Inheritance;

class vehicle2{
	public void vehicleinfo() {
		System.out.println("this is vehicle");
	}
	
}
class car2 extends vehicle2{
	public void carinfo() {
		System.out.println("this is car");
	}
	
}
class bus extends vehicle2{
	public void businfo() {
		System.out.println("this is bus");
	}
	
}

public class Hierarchical {

	public static void main(String[] args) {
		
		car2 obj=new car2();
		obj.carinfo();
		obj.vehicleinfo();

		bus ob=new bus();
		ob.businfo();
		ob.vehicleinfo();
		}

}
