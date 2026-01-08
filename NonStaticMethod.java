package module1;

public class NonStaticMethod {

 void add()
{
 int a=10; //local varaible
 int b=20;
 int c=a+b;
 System.out.println(c);
}
 void sub()
{
 int a=10;
 int b=20;
 int c=a-b;
 System.out.println(c);
}
 
 static void mul()
{
 int a=10;
 int b=20;
 int c=a*b;
 System.out.println(c);
}
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NonStaticMethod NSM= new NonStaticMethod();
		NSM.add();
		NSM.sub();
		mul();
		NonStaticmethodstsudentClass NC= new NonStaticmethodstsudentClass();
		NC.java();
		NC.selenium();
		
	}

}
