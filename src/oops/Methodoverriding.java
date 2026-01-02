package oops;

class Phone
{
	int a;
	public void call()
	{
		System.out.println("Call");
	}
	public void msg()
	{
		System.out.println("Message");
	}
}
class Samsung extends Phone
{

	@Override
	public void call() 
	{
		System.out.println("Smasung call");
		super.call();
		System.out.println(super.a);
	}

	@Override
	public void msg() 
	{
		System.out.println("Samsung message");
		super.msg();
	}
	
}
class Iphone extends Phone
{

	@Override
	public void call() 
	{
		System.out.println("Iphone call");
	}

	@Override
	public void msg() 
	{
		System.out.println("Iphone message");
	}
}


public class Methodoverriding {

	public static void main(String[] args) {
		
		Samsung s=new Samsung();
		s.call();
		s.msg();
		Iphone i=new Iphone();
		i.call();
		i.msg();

	}

}
