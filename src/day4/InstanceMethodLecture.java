package day4;

public class InstanceMethodLecture {

	public void greetDemo() {

		System.out.println("Learning Java");
	}
	
	public void greet() {

		System.out.println("Learning Spring");
	}
	
	
	
		public static void main(String[] args) {
			InstanceMethodLecture obj=new InstanceMethodLecture();
			obj.greetDemo();
			obj.greet();
		}

}
