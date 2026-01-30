package aggregration;

public class Aggregation2 {
	String city, state;
	Aggregation1 ref;
	public Aggregation2(String city,String state,Aggregation1 ref) {
		this.state=state;
		this.city=city;
		this.ref=ref;
		
	}
	public void display() {
		System.out.println(ref.name + "  "+ref.rollno+" "+ ref.address+" "+city+" "+state);
		
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aggregation1 ob1=new Aggregation1("Ris",24,"260 main");
		Aggregation2 ob2=new Aggregation2("Antigonish","NS",ob1);
		ob2.display();
       
	}

}
