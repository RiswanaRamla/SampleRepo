package polymorphism;

public class Child extends Parent{
	public void print(int a,int b) {
		super.print(1,0);
		int c=a-b;
		System.out.println(c);
	}
public static void main (String args[])
{
	Child ob1=new Child();
	ob1.print(53,34);
}
}
