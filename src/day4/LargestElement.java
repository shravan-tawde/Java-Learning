package day4;

public class LargestElement {

	public static void main(String[] args) {
		
		int [] num= {22,32,53,1,45,12,45,78,34};
		
//        int largest = num[0];
//
//        for (int i = 1; i < num.length; i++) {
//            largest = Math.max(largest, num[i]);
//        }
//        
//        System.out.println(largest);
//		

		
		int max=num[0];
		
		
		for (int i = 0; i < num.length; i++) {
			
			if(num[i]<max) {
				max=num[i];
			}
			
		}
		
		System.out.println(max);
		
	}

}
