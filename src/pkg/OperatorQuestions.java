package pkg;

public class OperatorQuestions {

	public static void main(String[] args) {
		
		 //write a program  to check if the two numbers 23 and 45 are equal
	     
	    System.out.println("--Question 1--");
	    int a=23,b=45;
	    
	    System.out.println(a==b);
	    
	    
	    
	    //assign values of variables aa  and bb as 55 and 70 respectively and check if both the conditions aa<50 and aa<bb are true
	    
	    System.out.println("--Question 2--");
	     int n1=55,n2=70;
	     
	     System.out.println(n1<50 && n1<n2);
	     
	     
	     System.out.println("--Question 3--");
	     
	     int a1=20,b1=10,temp;
	     //with variable
	     
	     temp=a1;
	     a1=b1;
	     b1=temp;
	     System.out.println("After swapping value of a1="+a1 +" value of b1="+b1);
	     
	     
	     //without variable
	      int a2=20,b2=10;
	      
	     a2=a2+b2; //20+10=30
	     b2=a2-b2; //30-10=20
	     a2=a2-b2; //30-20=10
	     
	     System.out.println("After swapping value of a2="+a2 +" value of b2="+b2);
	     
	     //int a=17 print 2nd digit
	     
	     System.out.println("--Question 4--");
	     
	     int a3=17;
	     int result=a3%10;
	     System.out.println("2nd digit="+ result);
	     
	     
	     
	     

	}

}
