package oops;

public class Accessmodifier {

	private int a;//private accesmodifier
	int b;//default accesmodifier
	protected int c;//protected accesmodifier
	public int d;//public accesmodifier
	public static void main(String[] args) {
		
      Accessmodifier ob=new Accessmodifier();
      System.out.println(ob.a);
      System.out.println(ob.b);
      System.out.println(ob.c);
      System.out.println(ob.d);
	}

}
