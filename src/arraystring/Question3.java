package arraystring;

import java.util.Scanner;

public class Question3 {

	public static void main(String[] args) {
		// Check a string is palindrome or not
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        Question3 ob=new Question3();
        String result=ob.Palindrome(input);
        System.out.println(result);
    
        scanner.close();

	}
	public String Palindrome(String input) 
	{
        input = input.toLowerCase(); 
        int left = 0;
        int right = input.length()-1;

        while (left < right)
        {
            if (input.charAt(left) != input.charAt(right)) 
            {
                return "The string is not a palindrome.";
            }
            left++;
            right--;
        }

        return "The string i a palindrome";
    }

}
