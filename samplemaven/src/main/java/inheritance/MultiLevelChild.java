package inheritance;

public class MultiLevelChild extends MultiLevelParent{

	public static void main(String[] args) {
		MultiLevelChild ob1=new MultiLevelChild();
		ob1.print();
		ob1.display2();
		ob1.display3();

	}
	public void display3() {
		System.out.println("Child");
	}

}
