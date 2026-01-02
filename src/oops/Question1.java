package oops;
//write a program with a base class Person having attributes name and age.Derive a class Student that adds an attribute student_id
//and a method display_student() to print all details

class Person
{
	String name;
	int age;
}

class Student extends Person
{
	int student_id;
	
	public void display_student()
	{
		 System.out.println("Name: "+name);
	     System.out.println("Age: "+age);
	     System.out.println("Student_id: "+student_id);
	}
}
public class Question1 {

	public static void main(String[] args) {
		
		Student s = new Student();
        s.name="Aparna";
        s.age=26;
        s.student_id=101;
        s.display_student();
        

	}

}
