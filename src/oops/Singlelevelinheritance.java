package oops;

class Parent
{
	int a;
	public void parentmethod()
	{
          System.out.println("Parent method");
	}
}

class Child extends Parent
{
	public void childmethod()
	{
		System.out.println("Child method");
	}
}
public class Singlelevelinheritance {

	public static void main(String[] args) {
		
		Child ob=new Child();
		ob.a=101;
		System.out.println(ob.a);
		ob.parentmethod();
		ob.childmethod();
		

	}

}
