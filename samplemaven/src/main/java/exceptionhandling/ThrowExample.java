package exceptionhandling;

public class ThrowExample {

	public static void main(String[] args) {
	
	 int age =1;
	 if (age>=18) {
		 System.out.println("Eligible");
	 }
	 else {
		 throw new NullPointerException ("Not eligible");
	 }

	}

}
