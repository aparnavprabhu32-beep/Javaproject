package arraystring;

public class Question8 {

	public static void main(String[] args) {
		// write a java program to insert a word in the middle of another string
		//insert "tutorial" in the middle of "java 3.0", so the result will be java tutorial 3.0
		String s="Java 3.0";
		System.out.println(s.substring(0,4)+" tutorial "+s.substring(5));

	}

}
