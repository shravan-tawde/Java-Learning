package day7;

public class CopyConstructorLecture {
	int empid;
	String empname;
	
	//parameterized constructor
	CopyConstructorLecture(int i,String n){
		empid=i;
		empname=n;
		System.out.println("ID: "+empid+" Name "+empname);
	}
	
	//copy constructor
	CopyConstructorLecture(CopyConstructorLecture s){
		
		empid=s.empid;
		empname=s.empname;
		System.out.println("Employee id: "+empid+" Employee Name: "+empname);
	}
	

	public static void main(String[] args) {
		
		CopyConstructorLecture emp1=new CopyConstructorLecture(101,"rohan");
		CopyConstructorLecture empdata=new CopyConstructorLecture(emp1);
		
		
	}

}
