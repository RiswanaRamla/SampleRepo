package accessmodifiers;

public class Access1 {
	public void display() {
		System.out.println("Public");
	}
	private void display1() {
		System.out.println("Private");

	}
	protected void display2() {
		System.out.println("protected");
	
	}
	void display3() {
		System.out.println("default");
	}
	
	public static void main (String args[])
	{
	Access1 ob1=new Access1();
	ob1.display();
	ob1.display1();
	ob1.display2();
	ob1.display3();
	
	
			
	}
}
