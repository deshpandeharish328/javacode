package Module2;

public class GlobalVariable2 {

	  static int a=10;
	  static int b=15;
	  
	  static void add()
	  {
		  b=20;
		  int c=a+b;
		  System.out.println("addition of two number:"+ c);
	
	  }
	  
	  static void sub()
	  {
		  int c=a-b;
		  System.out.println("sub of two number:"+ c);
	
	  }
	  
	  static void mult()
	  {
		  int c=a*b;
		  System.out.println("mul of two number:"+ c);
	
	  }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add();
		sub();
		mult();
          
	}

}
