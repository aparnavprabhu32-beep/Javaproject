package oops;

public class Methodoverloading {

	public static void main(String[] args) {
		
            Methodoverloading ob=new Methodoverloading();
            ob.add(2.5,2);
            ob.add(2,2.5);
            ob.add(5,3);
            ob.add(3,2,1);
	}

	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,int c)
	{
		int ans=a+b+c;
		System.out.println(ans);
	}
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}
	public void add(double a,int b)
	{
		double c=a+b;
		System.out.println(c);
	}
}
