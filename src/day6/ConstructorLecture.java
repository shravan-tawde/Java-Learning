package day6;

public class ConstructorLecture {
	
	ConstructorLecture(){
		System.out.println("Hello Constructor");
	}
	
	ConstructorLecture(String name){
		System.out.println("user name is: "+name);
	}
	
	
	

	public static void main(String[] args) {
		
		ConstructorLecture obj=new ConstructorLecture();
		ConstructorLecture obj1=new ConstructorLecture("Shravan");
		
		
		
		
	}

}
