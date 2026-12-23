package day6;

public class Constructor2 {
	
	int empage;
	String empname;
	
	Constructor2(int age, String name){
		empage=age;
		empname=name;
		System.out.println("Employe age is: " +age+ "and name is: "+name);
	}

	public static void main(String[] args) {
		Constructor2 emp1=new Constructor2(21,"Shravan");
		Constructor2 emp2=new Constructor2(25,"Om");
		Constructor2 emp3=new Constructor2(32,"vivek");
		Constructor2 emp4=new Constructor2(24,"ajay");
		
		System.out.println("user age is : "+emp1.empage+"userf name is : "+emp1.empname);
		
	}

}
