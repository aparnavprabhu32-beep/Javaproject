package arraystring;

import java.util.Scanner;

public class Singledimensionalarray {

	public static void main(String[] args) {
		
		int[] ar=new int[5];
		System.out.println("Enter the numbers");
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<5;i++)
		{
			ar[i]=sc.nextInt();
		}
		System.out.println("Entered numbers are ");
		for(int v:ar)//for(int i=0;i<5;i++)
		{
			System.out.println(v);//System.out.println(ar[i]);
		}

	}

}
