package day3;

import java.util.Scanner;

public class Scannerlecture {
	
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter your age");
		
		 int age=s.nextInt();
		 
		 System.out.println("enter you name");
		 
		 String name =s.next();
		 
		 System.out.println("user age is " + age+ "and name is" + name);
	}

}
