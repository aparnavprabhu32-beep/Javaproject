package controlstatements;

public class Jumpingstmts {

	public static void main(String[] args) {
		
		//to print 1 to 10 number and also stop when the number is 5
		
		for(int i=1;i<=10;i++)
		{
			
			if(i==5)
			{
				//break;
				continue; //skip 5 and continue to print rest of the number
			}
			System.out.println(i);
		}
	}

}
