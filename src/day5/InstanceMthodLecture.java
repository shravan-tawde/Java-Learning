package day5;

public class InstanceMthodLecture {
	void userdata(String name, int age) {
		System.out.println("User Name is: "+name+" and age is: "+age);
	}

	public static void main(String[] args) {
		InstanceMthodLecture obj=new InstanceMthodLecture();
		obj.userdata("Shravan", 21);
		
	}

}





