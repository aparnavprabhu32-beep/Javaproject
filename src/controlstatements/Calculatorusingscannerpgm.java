package controlstatements;

import java.util.Scanner;

public class Calculatorusingscannerpgm {

	public static void main(String[] args) {
		
		//to do calculation using scanner class and do while
		char c;
		do {
	    System.out.println("enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("choose an operation");
		char choice=sc.next().charAt(0);
		
		switch(choice)
		{
		case '+':System.out.println("Addition= "+(a+b));
		break;
		case '-':System.out.println("Substraction= "+(a-b));
		break;
		case '*':System.out.println("Multiplication= "+(a*b));
		break;
		case '/': if(b==0)
			{
			System.out.println("error");
			}
		else
		{
			System.out.println("Division= "+(a/b));
		}
		break;
		case '%':System.out.println("Modulus= "+(a%b));
		break;
		default:System.out.println("invalid");
	   }
		System.out.println("do you want to continue?y/n");
		c=sc.next().charAt(0);
		
		}while(c=='y' || c=='Y');

	}

}
