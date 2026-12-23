package revision_practice;

import java.util.Scanner;

public class EvenOddNumber {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		
		
		System.out.println("Number is: ");
		int num=s.nextInt();
		
		if(num%2==0) {
			System.out.println("Even Number");
		}
		else {
			System.out.println("Odd Number");
		}
		
		
//		int num=4;
//		
//		if (num%2==0) {
//			System.out.println("Even Number");
//		}
//		else {
//			System.out.println("Odd Number");
//		}
	}

}
