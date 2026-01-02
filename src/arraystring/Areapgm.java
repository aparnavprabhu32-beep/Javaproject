package arraystring;

import java.util.Scanner;

public class Areapgm {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius");
		int r=sc.nextInt();
		Areapgm a=new Areapgm();
		a.circle(r);
		
		System.out.println("Enter length and breadth");
		int length=sc.nextInt();
		int breadth=sc.nextInt();
		int rectarea=a.rectangle(length,breadth);
		System.out.println("Rectanglearea="+rectarea);
		
		double trianglearea=a.triangle();
		System.out.println("Trianglearea="+trianglearea);
		
		a.square();

	}
	//circle method without returntype and with parameter
	public void circle(int r)
	{
		double circlearea=3.14*r*r;
		System.out.println("Circlearea="+circlearea);
	}
	//rectangle method with returntype and with parameter
	public int rectangle(int length,int breadth)
	{
		int rectArea=length*breadth;
		return rectArea;
	}
    //triangle method with returntype and without parameter
	public double triangle()
	{
		int b=10,h=5;
		double trianglearea=0.5*b*h;
		return trianglearea;
	}
	//square method without returntype and without parameter
	public void square()
	{
		int a=5;
		int squarearea=a*a;
		System.out.println("Squarearea="+squarearea);
	}
}
