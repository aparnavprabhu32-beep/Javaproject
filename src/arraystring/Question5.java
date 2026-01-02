package arraystring;

public class Question5 {

	public static void main(String[] args) {
		// write a program in java to make a pattern as below
		//1
		//2 3
		//4 5 6
		//7 8 9 10
		int k=1;
		for(int i=0;i<5;i++)
		{
			for(int j=0;j<i;j++)
			{
				System.out.print(k +" ");
				k++;
			}
			System.out.println();
		}

	}

}
