package arraystring;

public class Stringpgm {

	public static void main(String[] args) {
		
		String s=" hi  ";
		String s1="hi welcome to luminar";
        String s2="Hi";
        
        //equals() and equalsignorecase()
        System.out.println(s.equals(s1));
        System.out.println(s.equals(s2));
        System.out.println(s.equalsIgnoreCase(s2));
        
        //concat()
        System.out.println(s.concat(s1));
        System.out.println(1+3+s+4+5+s2);
        
        //length()
        System.out.println(s.length());
        
        //trim()
        System.out.println(s.trim());
        
        //contains()
        System.out.println(s1.contains("luminar"));
        
        //tolowercase() and touppercase()
        System.out.println(s.trim().toUpperCase());
        System.out.println(s.toLowerCase());
        
        //tocharArray()
        char[] c=s1.toCharArray();
        for(char value:c)
        {
        	System.out.println(value);
        }
      
        //replace
        System.out.println(s1.replace("hi", "hello"));
        
        //split
        String[] st=s1.split(" ");
        for(String val:st)
        {
        	System.out.println(val);
        }
        
        //startswith and endswith
        
        System.out.println(s1.startsWith("Hello"));
        System.out.println(s1.endsWith("luminar"));    
        
        //substring
        
        System.out.println(s1.substring(3, 8));
        
        //charAt()
        System.out.println(s1.charAt(3));
	}

}
