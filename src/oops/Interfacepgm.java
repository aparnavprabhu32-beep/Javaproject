package oops;


interface Car
{
	int a=50;
	void speed();
    void mileage();
}
interface Carworkshop
{
	void workshopmethod();
}
class Kia implements Car,Carworkshop
{

	@Override
	public void speed() 
	{
		System.out.println("Kia speedlimit");
	}

	@Override
	public void mileage() 
	{
		System.out.println("Kia mileage");
	}

	@Override
	public void workshopmethod() 
	{
	    System.out.println("Kia workshop");
	}
	
}

public class Interfacepgm {

	public static void main(String[] args) {
		
             Kia k=new Kia();
             k.speed();
             k.mileage();
             k.workshopmethod();
             System.out.println(Kia.a);
	}

}
