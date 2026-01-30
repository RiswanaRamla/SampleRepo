package abstraction;

public class AbstarctChild extends AbstractParent{
	
	public void print() {
		System.out.println("Childmethod");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AbstarctChild ob1=new AbstarctChild();
		ob1.sum();
		ob1.display();
		ob1.print();
		// reference creation
		AbstractParent ref=new AbstarctChild();
		ref.sum();
		
		ref.display();

	}

	@Override
	public void sum() {
		// TODO Auto-generated method stub
		int a=10;
		int b=34;
		int c=a+b;
		System.out.println(c);
		
	}

}
