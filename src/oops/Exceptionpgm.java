package oops;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exceptionpgm {

	public static void main(String[] args) throws FileNotFoundException {
		
		try
		{
		FileInputStream ob=new FileInputStream("E://book1.xlsx");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("FileNotFound exception");
		}
		System.out.println("End");
		
		try
		{
		int a=40,b=0;
		double c=a/b;
		System.out.println(c);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("Arithmetic exception");
		}
		System.out.println("End1");

		
		try
		{
			String s=null;
			System.out.println(s.length());
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("NullPointer exception");
			
		}
		System.out.println("End2");
	}

}
