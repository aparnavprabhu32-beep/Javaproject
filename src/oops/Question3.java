package oops;

interface BasicAnimal 
{
    void eat();
    void sleep();
}

class Monkey
{
	public void jump()
	{
		System.out.println("Monkey jump method");
	}
	public void bite()
	{
		System.out.println("Monkey bite method");
	}
}

class Human extends Monkey implements BasicAnimal
{
	public void speak()
	{
		System.out.println("Human speak method");
	}

	@Override
	public void eat() 
	{
		System.out.println("Basic animal eat method");
	}

	@Override
	public void sleep() 
	{
		System.out.println("Basic animal sleep method");
	}
}

public class Question3 {

	public static void main(String[] args) {
		Human c = new Human();
        c.jump();    
        c.bite();     
        c.speak();    
        c.eat();      
        c.sleep();    

	}

}
