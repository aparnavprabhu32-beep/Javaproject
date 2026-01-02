package oops;

//Create a class named Member having the following data members
//1. Name 2. Age 3. Phoneno 4. address 5. salary
//it also has a method printdetails which print all the details of members.
//Two classes Employee and Manager inherits the Member class.The Employee and Manager classes have dataMembers specialization & department respectively.
//Assign values to an employee and manager by making an object of both of these class and print the same.
class Member
{
	String name;
	int age;
	long phoneno;
	String address;
	int salary;
	public void printdetails()
	{
		System.out.println("Name="+name);
		System.out.println("Age="+age);
		System.out.println("Phonenumber="+phoneno);
		System.out.println("Address="+address);
		System.out.println("Salary="+salary);
	}
}
class Employee extends Member
{
	String specialization;
	public void employeedetails()
	{
		System.out.println("Specialization="+specialization);
	}
}
class Manager extends Member
{
	String department;
	public void managerdetails()
	{
		System.out.println("Department="+department);
	}
}

public class Inheritancequestion {

	public static void main(String[] args) {
		
		Employee emp=new Employee();
		emp.name="Aparna";
		emp.age=26;
		emp.phoneno=1234567890;
		emp.address="qwerty";
		emp.salary=15000;
		emp.printdetails();
		emp.specialization="Testing";
		emp.employeedetails();
		Manager man=new Manager();
	    man.department="BCA";
	    man.managerdetails();
		

	}

}
