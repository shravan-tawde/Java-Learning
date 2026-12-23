package revision_practice;

import java.util.Scanner;

public class LargestTwoNumber {

	public static void main(String[] args) {
		
//		int a=10;
//		int b=30;
//		
//		if(a>b) {
//			System.out.println("A is Greater number");
//		}
//		else if(b>a) {
//			System.out.println("B is greater number");
//		}
//		
//		else {
//			System.out.println("Both are equal");
//		}
		
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter Number 1 :");
		int num1=s.nextInt();
		
		
		System.out.println("Enter Number 2 :");
		int num2=s.nextInt();
		
		if(num1>num2) {
			System.out.println("greatest Number is: "+num1);
		}
		else if (num2>num1){
			System.out.println("gretest Numberis: "+num2);
		}
		
		else {
			System.out.println("Both Number is Equal");
			
		}

		
	}

}
