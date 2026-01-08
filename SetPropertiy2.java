package Module3.OCT06;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetPropertiy2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Set<String> s= new HashSet<String>();
		
		s.add("Entain");
	   s.add("Hari");;
		s.add("VALUE");
		s.add("XRG");
		s.add("XRG");
	
				
		System.out.println(s);
		
		Iterator<String> i1=  s.iterator();
		 System.out.println("Forward iteration using iterator");
	        while (i1.hasNext()) 
	        {
	           System.out.println(i1.next());
	        }
	        
	
		

	}

}
