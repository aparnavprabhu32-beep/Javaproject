package oops;

abstract class PhoneDetails
{
	abstract public void call();
	abstract public void msg();
	abstract public void phoneclr();
	public void display()
	{
		System.out.println("Phone display");
	}
}
class Vivo extends PhoneDetails
{

	@Override
	public void call()
    {
		System.out.println("Vivo call");	
	}

	@Override
	public void msg() 
	{
		System.out.println("Vivo msg");
	}

	@Override
	public void phoneclr() 
	{
		System.out.println("Black");
	}
	
}
class Realme extends PhoneDetails
{

	@Override
	public void call() 
	{
		System.out.println("Realme call");
	}

	@Override
	public void msg() 
	{
		System.out.println("Realme msg");
	}

	@Override
	public void phoneclr() 
	{
		System.out.println("Gold");	
	}

	
}

public class Abstractclass {

	public static void main(String[] args) {
           Realme r=new Realme();
           r.call();
           r.msg();
           r.display();
           r.phoneclr();
           Vivo v=new Vivo();
           v.call();
           v.msg();
           v.display();
           v.phoneclr();
	}

}
