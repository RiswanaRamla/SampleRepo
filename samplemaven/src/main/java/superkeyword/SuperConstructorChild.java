package superkeyword;

public class SuperConstructorChild extends SuperConstructorParent{
	
   public SuperConstructorChild () {
	   super();
	   System.out.println("Child Constructor");
	   
   }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperConstructorChild  ob1=new SuperConstructorChild();
		
     
	}

}
