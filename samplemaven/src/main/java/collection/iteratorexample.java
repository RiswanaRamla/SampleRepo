package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class iteratorexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Set s= new HashSet();
        s.add(34);
        s.add(35);
        s.add(36);
        
        Iterator it =s.iterator();
        while(it.hasNext())
        {
        	System.out.println(it.next());
        }
        it.remove();
        System.out.println(s);
	}

}
