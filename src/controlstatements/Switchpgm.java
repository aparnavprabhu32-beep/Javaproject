package controlstatements;

public class Switchpgm {

	public static void main(String[] args) {
		
String day="f";
		
		switch(day)
		{
		case "a":System.out.println("Monday");
		break;
		case "b":System.out.println("Tuesday");
		break;
		case "c":System.out.println("Wednesday");
		break;
		case "d":System.out.println("Thursday");
		break;
		case "e":System.out.println("Friday");
		break;
		case "f":System.out.println("Saturday");
		break;
		case "g":System.out.println("Sunday");
		break;
		default:System.out.println("Invalid choice");
		}
	}

}
