package day6;

public class InstanceMethodLecture {
	
	int age=25; //instance variable
	
	static String name="shravan"; //static variable

	public void greet() {
		int c=3; //local variable
		
		System.out.println(age);
		System.out.println("user age is : "+c);
	}
	public static void main(String[] args) {
		InstanceMethodLecture obj=new InstanceMethodLecture();
		
		System.out.println(obj.age);
		System.out.println(InstanceMethodLecture.name);
		obj.greet();
	}

}



