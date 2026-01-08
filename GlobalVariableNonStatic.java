package Module2;

public class GlobalVariableNonStatic {
	
	  static int a=10;// Global variable
	  int b=40; //Global variable
	 


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		       a=100;
		
	//	
		System.out.println("the updated value is :" + a);
	
		
		// how to update the non static global varaible
	GlobalVariableNonStatic GV = new GlobalVariableNonStatic();
	      GV.b=300;
		
		System.out.println("the updated value is:"+ GV.b);
		
	}

}
