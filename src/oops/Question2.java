package oops;
//implement a base class Shape with a method area().Derive two classes Rectangle and Circle that implement the area() method differently.

class Shape 
{
    public void area() 
    {
        System.out.println("Area method");
    }
}
    
    class Rectangle extends Shape 
    {
        int length;
        int breadth;
      
        @Override
        public void area()
        {
            int r=length * breadth;
            System.out.println("Rectangle Area: " +r);
            super.area();
        }
    }
    
    class Circle extends Shape 
    {
    	double radius;
    	 
        @Override
        public void area()
        {
            double c = 3.14 * radius * radius;
            System.out.println("Circle Area: " +c);
            super.area();
        }
    }
    
public class Question2 {

	public static void main(String[] args) {
		
		 Rectangle s1 = new Rectangle(); 
		 s1.length=10;
		 s1.breadth=5;
		 Circle s2 = new Circle(); 
	     s2.radius=2.5;
          
	     s1.area(); 
	     s2.area();

	}

}
