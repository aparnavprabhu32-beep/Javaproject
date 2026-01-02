package arraystring;

public class Areaofshapespgm {

	public static void main(String[] args) {
		
               Areaofshapespgm ob=new Areaofshapespgm();
               ob.circle();
               int rectangle=ob.rectangle(10,5);
               System.out.println("Area of rectangle="+rectangle);
               double triangle=ob.triangle(10,5);
               System.out.println("Area of triangle="+triangle);
               ob.square();


	}
	//area of circle //method without returntype and without parameter
	
	public void circle()
	{
		double r=5,c;
		c=3.14*r*r;
		System.out.println("Area of circle="+c);
	}
	
	//area of rectangle //ethod with returntype and with parameter
	
	public int rectangle(int l,int b)
	{
		int r=l*b;
		return r;
	}
	
	//area of triangle //ethod with returntype and with parameter
	
	public double triangle(int b,int h)
	{
		double t=0.5*b*h;
		return t;
	}
	
	//area of square //method without returntype and without parameter
	
	public void square()
	{
		int a=5,s;
		s=a*a;
		System.out.println("Area of square="+s);
	}

}
