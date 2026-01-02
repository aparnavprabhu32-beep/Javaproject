package arraystring;

public class Methodpgm {

	public static void main(String[] args) {
		
		Methodpgm ob=new Methodpgm(); //classname objectname=new classname;//create an object
		ob.add();
		int sub=ob.sub();
		System.out.println("Substraction="+sub);
		int mul=ob.mul(20,3);
		System.out.println("Multiplication="+mul);
		ob.div(40,2);

	}
	
	//1.method without returntype and without parameter
	
	public void add()
	{
		int a=30,b=50,c;
		c=a+b;
		System.out.println("Addition="+c);
	}

	//2.method with returntype and without parameter
	
	public int sub()
	{
		int a=50,b=20,c;
		c=a-b;
		return c;
	}
	
	//3.method with returntype and with parameter
	
	public int mul(int a,int b)
	{
		int c=a*b;
		return c;
	}
	
	//4.method without returntype and with parameter
	
	public void div(int a,int b)
	{
		double c=a/b;
		System.out.println("Division="+c);
	}
}
