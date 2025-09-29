import java.util.*;
public class Student 
{
	  static int unqid = 123;
	    private String id;
	    private String name;
	    private String emailId;
	    private long contact;
	    private Address address;
	    private int eduIndx =0;
	    private Education[] education = new Education[5];
	    private Mock[] mock = new Mock[5];

	    {
	        id = "QSP" + unqid++;
	    }

	    Student(String name, String emailId, long contact, Address address) {
	        this.name = name;
	        this.emailId = emailId;
	        this.contact = contact;
	        this.address = address;
	        this.education = addEducation();
	    }
	    public String getName()
	    {
	    	return name;
	    }

	    private Education[] addEducation() {
	        int indx = 0;
	        Education[] arr = new Education[5];
	        for (int i = 0; i < arr.length; i++) {
	            System.out.println("ENTER YOUR EDUCATION DETAILS");

	            System.out.print("Course  :  ");
	            String course = new Scanner(System.in).nextLine();

	            System.out.print("University :  ");
	            String university = new Scanner(System.in).nextLine();

	            System.out.print("YOP  :  ");
	            int yop = new Scanner(System.in).nextInt();

	            System.out.print("CGPA  :  ");
	            double cgpa = new Scanner(System.in).nextDouble();

	            Education edu = new Education(course, university, yop, cgpa);
	            arr[i] = edu;
	            indx++;
	            System.out.println();
	            System.out.println("Do You want to add More edu Details Yes/No  ");
	            String resp = new Scanner(System.in).nextLine();
                if (resp.equalsIgnoreCase("NO")) break;
	        }
	        eduIndx = indx;
	        return arr;
	    }

	    public String toString() {
	        return "Student [Name= " + name + ", EmailId= " + emailId + ", Contact= " + contact + ", Address= " + address + "]";
	    }
	    
	    public Education[] getEducationDetails()
	    {
	    	return education;
	    }
       public int getEduIndx()
       {
    	   return eduIndx;
       }
}