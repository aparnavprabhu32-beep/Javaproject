package controlstatements;

public class Nestedforlooppgm {

	public static void main(String[] args) {
		
		//to print pattern
		
		 for(int i=1;i<=4;i++) //outerloop
		 {
			 for(int j=1;j<=i;j++) //innerloop
			 {
				 System.out.print("* ");
			 }
			 System.out.println();
		 }

	}

}
