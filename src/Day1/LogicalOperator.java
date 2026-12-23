package Day1;

public class LogicalOperator {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		int c=5;
		
//      Add Operator (&&)
//		Returns true only if both condition are true
		
		if(a<b && b>c) {
			System.out.println("Both condition are TRUE(a<b && b>c");
		}
		else {
			System.out.println("At least one condition is FALSE (a<b && b>c)");
				
		}
		
		
//		OR OPERATOR(||)
//		Returns true if at least one condition are true
		if(a>b || b>c) {
			System.out.println("at least one condition is TRUE(a>b || b>c");
		}
		else {
			System.out.println("Both condition are FALSE (a>b || b>c)");
				
		}

		
		
	}

}
