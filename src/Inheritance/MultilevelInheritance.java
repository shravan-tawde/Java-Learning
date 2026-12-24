package Inheritance;

class vehicle1{

public void display() {
	System.out.println("this is vehicle class");
}
}

class car1 extends vehicle1{
public void  displaycar() {
	System.out.println("this is a car class");
}
}

class bike extends car1{
public void bikedata() {
	System.out.println("this is bike classes");
}

}



public class MultilevelInheritance {
	
	
	public static void main(String[] args) {
		
		bike ob=new bike();
		ob.display();
		ob.bikedata();
		
		
		
		
	}	
		
	}

