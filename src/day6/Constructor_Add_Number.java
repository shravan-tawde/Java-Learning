package day6;

public class Constructor_Add_Number {
	
	int empnum1;
	int empnum2;
	
	Constructor_Add_Number(int num1, int num2){
		empnum1=num1;
		empnum2=num2;
		System.out.println(num1+num2);
	}
	

	public static void main(String[] args) {
		
		Constructor_Add_Number name1=new Constructor_Add_Number(21,22);
		
		
	}

}
