package inheritance;

public class ChildSingle extends SingleParent {
public static void main (String args[]) {
	ChildSingle ob1=new ChildSingle();
	ob1.print();
	ob1.display();

}
public void print()
{
	System.out.println("child");
}
}
