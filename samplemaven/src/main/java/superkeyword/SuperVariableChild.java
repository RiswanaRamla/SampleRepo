package superkeyword;

public class SuperVariableChild  extends SuperVariableParent {
	int a=15;
	public void print() {
		System.out.println(a);
		System.out.println(super.a);
		
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SuperVariableChild ob1=new SuperVariableChild();
		ob1.print();
		
        

}
}
