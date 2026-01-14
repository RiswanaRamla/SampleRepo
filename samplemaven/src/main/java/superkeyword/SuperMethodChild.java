package superkeyword;

public class SuperMethodChild extends SuperMethodParent{
	public void display() {
		System.out.println("Child");
		super.display();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperMethodChild ob1=new SuperMethodChild();
		ob1.display();

	}

}
