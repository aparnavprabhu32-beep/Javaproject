package pkg;

public class Operators {

	public static void main(String[] args) {
		
		System.out.println("----Arithmetic Operator----");
		
		int a=20,b=30;
		System.out.println("a+b="+(a+b)); //50
		System.out.println("a-b="+(a-b)); //-10
		System.out.println("a*b="+(a*b)); //600
		System.out.println("a/b="+(a/b)); //quotient=0
		System.out.println("a%b="+(a%b)); //reminder=20
		
		System.out.println("----Assignment Operator----");
		
		//int c=b;
		System.out.println(a+=b); //a=a+b =50
		System.out.println(a-=b); //a=a-b =50-30=20
		
		System.out.println("----Relational Operator----");
		
		int n1=30,n2=10;
		System.out.println(n1==n2); //false
		System.out.println(n1>n2); //true
		System.out.println(n1<n2); //false
		
		System.out.println("----Logical Operator----");
		
	//	  A     B    A&&B    A||B   !A    !B
	// 	  0     0     0       0      1     1
	//    1     0     0       1      0     1	
	//    0     1     0       1      1     0	
    //    1     1     1       1      0     0
		
		
		String un="abc";
		String pswd="abc123";
		
		System.out.println(un=="abc" && pswd=="abc123"); //true
		System.out.println(un=="abc" || pswd=="abc12"); //true
		System.out.println(!(un=="abc")); //false
		
		
	    System.out.println("----Unary Operators----");
	    
	    //++ increment //post and pre increment
	    //-- decrement //post and pre decrement
	    
	    
	    int v=20;
	    System.out.println(v++); //post increment-20
	    System.out.println(v); //changed value after post increment-20+1=21
	    System.out.println(++v); //changed value after pre increment-21+1=22
	    
	    System.out.println("----Ternary Operator----");
	    
	    //variable=condition?exp1:exp2
	    
	    String v1=n1>n2?"n1 is greater":"n2 is greater";
	    System.out.println(v1);
	    
	   
	     
	     
	    
	    
		
		
		}

}
