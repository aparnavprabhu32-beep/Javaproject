package oops;

class Studentinfo
{
	private String name;
	private int id;
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id) 
	{
		this.id = id;
	}
	
}

public class Encapsulationpgm {

	public static void main(String[] args) {
		Studentinfo ob=new Studentinfo();
		ob.setId(101);
		ob.setName("Aparna");
		System.out.println(ob.getId());
		System.out.println(ob.getName());
		

	}

}
