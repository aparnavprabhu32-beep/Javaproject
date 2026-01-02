package pkg;

import java.util.Scanner;

public class Arrayoddeven {

	public static void main(String[] args) {
		{	
			int[] ar=new int[5];
			int even=0;
			int odd=0;
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the numbers");
			for(int i=0;i<5;i++)
			{
				ar[i]=sc.nextInt();
			}
			for(int i=0;i<5;i++)
			{
				if(ar[i]%2==0)
				{
					even++;
				}
				else
				{
					odd++;
				}
			}
			System.out.println("Evencount="+even);
	                System.out.println("Oddcount="+odd);
		}


	}

}
