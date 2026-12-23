package day4;

public class InstanceMethodNamePrint {
	
	public void name() {
		System.out.println("My Name is Shravan!");
	}

	public static void main(String[] args) {
		
		InstanceMethodNamePrint n=new InstanceMethodNamePrint();
		n.name();

	}

}
