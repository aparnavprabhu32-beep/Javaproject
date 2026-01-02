package controlstatements;

public class Calculatorpgmusingswitch {

	public static void main(String[] args) {
		int a=20;
		int b=30;
		char op='+';
		
		switch(op)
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


	}

}
