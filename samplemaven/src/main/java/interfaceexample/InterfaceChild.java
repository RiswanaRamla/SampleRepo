package interfaceexample;

public class InterfaceChild implements Interface1{
	public void show() {
		System.out.println("Child");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InterfaceChild ob1= new InterfaceChild();
		ob1.show();
		ob1.display();
		ob1.print();
		

	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Hello");
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("interface");
	}

}
