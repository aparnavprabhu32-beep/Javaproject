package arraystring;

public class Student {
	int stid;
	String stname;
	String qualification;
	
	public Student(int stid,String stname,String qualification)
	{
		this.stid=stid;
		this.stname=stname;
		this.qualification=qualification;
	}

	public static void main(String[] args) {
		
             Student st1=new Student(101,"Aparna","BCA");
             Student st2=new Student(102,"Arathy","MBA");
             st1.display();
             st2.display();
	}
	public void display()
	{
		System.out.println("Studentid:"+stid);
		System.out.println("Studentname:"+stname);
		System.out.println("Qualification:"+qualification);
		System.out.println("---------------------------");
	}

}
