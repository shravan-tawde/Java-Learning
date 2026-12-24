package Inheritance;

class vehicle{
	public void display() {
		System.out.println("this is vehicle class");
	}
}

class car extends vehicle{
	public void  displaycar() {
		System.out.println("this is a car class");
	}
}


public class SingleInheritance {

	public static void main(String[] args) {
		car  c=new car();
		
		c.display();
		c.displaycar();
		

	}

}

