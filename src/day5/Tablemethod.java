package day5;

public class Tablemethod {
	
	static void table(int num) {
		for(int i=1;i<=10;i++) {
		System.out.println(num+"X"+i+"="+(num*i));
		}
	}

	public static void main(String[] args) {
		Tablemethod.table(12);
		Tablemethod.table(2);
		
		

	}

}




