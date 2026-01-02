package oops;

class Animal
{
	public void animalmethod()
	{
		System.out.println("Animal method");
	}
}
class Dog extends Animal
{
	public void dogmethod()
	{
		System.out.println("Dog method");
	}
}
class BabyDog extends Dog
{
	public void babydogmethod()
	{
		System.out.println("Baby dog method");
	}
}

public class Multilevelinheritance {

	public static void main(String[] args) {
		
		BabyDog ob=new BabyDog();
		ob.animalmethod();
		ob.dogmethod();
		ob.babydogmethod();

	}

}
