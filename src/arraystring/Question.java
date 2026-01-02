package arraystring;

import java.util.Scanner;

public class Question {

	public static void main(String[] args) {
		// declare integer array and find sum
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        System.out.println("Enter numbers");
        int[] ar=new int[size];
        int sum=0;
        for(int i=0;i<size;i++)
        {
        	ar[i]=sc.nextInt();
        	sum=sum+ar[i];
        }
       
        System.out.print("Sum = "+sum);
        
	}

}
