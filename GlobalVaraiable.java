package Module2;

public class GlobalVaraiable {
	
	 int a=10;// Global variable
	 static int b=40; //Global variable
	 
	void son()
	{
		a=15;
		System.out.println(a);
	}
	 
	static void son1()
	 {
		 System.out.println(b);
	 }
	static void son2()
	 { 
		b=45; //local variable
		System.out.println(b); 
	 }

	public static void main(String[] args) {
		     int a=25;  // local variable
		     int b=20; //local variable
		     
		//  System.out.println(b);
		  son1();
		  son2();
		
		  GlobalVaraiable s= new GlobalVaraiable();
		  
		  s.son();
	}

}
