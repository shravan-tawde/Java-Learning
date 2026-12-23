package day5;

public class AddNumberMethod {
	
	void add(int num1,int num2) {
		System.out.println("Sum of two number: "+(num1+num2));
	}
	
	static void mul(int z, int y) {
		int u=z*y;
		System.err.println(u);
	}

	public static void main(String[] args) {
		AddNumberMethod ad=new AddNumberMethod();
		ad.add(12, 34);
		
		AddNumberMethod.mul(3, 5);

	}

}


