package module1;

public class StaticMethodofDifferentClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       double value=	Math.random();//  math is the class name and random is the method name
	       System.out.println(value);
	       double value1  = Math.sqrt(100);
	       System.out.println(value1);
	       int value2 =Math.min(100, 40);
	       System.out.println(value2);
	        int value3  = Math.max(100, 150);
	        System.out.println(value3);
	     int subvalue = Math.subtractExact(20, 10);
	     System.out.println("the substracted value:" + subvalue);
	      System.out.println(Math.multiplyExact(20, 10));
	     System.out.println(Math.abs(-100) );    
	}

}
