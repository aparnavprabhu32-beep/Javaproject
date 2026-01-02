package oops;

class AnimalDetails
{
	public void animaldetails()
	{
		System.out.println("Animal method");
	}
}
class Tiger extends AnimalDetails
{
	public void tigermethod()
	{
		System.out.println("Tiger method");
	}
}
class Lion extends AnimalDetails
{
	public void lionmethod()
	{
		System.out.println("Lion method");
	}
}

public class Hierarchialinheritance {

	public static void main(String[] args) {
		
             Tiger t=new Tiger();
             t.animaldetails();
             t.tigermethod();
             
             Lion l=new Lion();
             l.animaldetails();
             l.lionmethod();
	}

}
