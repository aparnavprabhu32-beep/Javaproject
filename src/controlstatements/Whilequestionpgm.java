package controlstatements;

public class Whilequestionpgm {

	public static void main(String[] args) {
		
		int n=3456;
		int count=0;
		while(n>0) //3456>0  //345>0  //34>0  //3>0
		{
			n=n/10; //3456/10=345  //345/10=34  //34/10=3  //3/10=0
			count++; //1  //2  //3  //4
		}
          System.out.println("digitcount= "+count);
	}

}
