package day5;

public class ReturnMethod {
	
	public String greet() {
		return "hello";
	}

	public static void main(String[] args) {
		ReturnMethod obj=new ReturnMethod();
		
		
		// First way
		
		System.out.println(obj.greet());
		
       // Second way
		
		String msg=obj.greet();
		System.out.println(msg);
		
		
	}

}
