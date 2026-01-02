package oops;

public class Staticfinal {

	String name;
	static String companyname="Luminar";
	static final double pi=3.14;
	
	public static void main(String[] args) {
		
		System.out.println(companyname);
		System.out.println(companyname="Luminar Technolab");
		
		Staticfinal ob=new Staticfinal();
		System.out.println(ob.name="Aparna");
		System.out.println(ob.pi);

	}

}
