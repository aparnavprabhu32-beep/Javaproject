package controlstatements;

public class Nestedifpgm {

	public static void main(String[] args) {
		
int weight=60,age=20;
		
		if(age>=18)
		{
			if(weight>55)
			{
				System.out.println("You are eligible for blood donation");
			}
			else
			{
				System.out.println("You are not eligible for blood donation:You are underweight");
			}
		}
			else
			{
				System.out.println("You are not eligible for blood donation: Minimum age is 18");
			}
	}

}
