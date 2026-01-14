package inheritance;

public class Child1 extends HierParent{

	public static void main(String[] args) {

		Child1 c=new Child1();
		c.printP();
		c.print();

	}
	public void print() {
		System.out.println("Child1");
	}

}
