import java.util.Scanner;

public class StudentApp
{
	 static int indx = 0;
	 static Student[] arr = new Student[20];
	 public static void main(String[]args)
	 {
		 for(;;)
		 {
	       System.out.println();
	       System.out.println("WELCOME");
	       System.out.println("1. ADD STUDENT");
	       System.out.println("2. UPDATE STUDENT");
	       System.out.println("3. ALL STUDENT");
	       System.out.println("4. ADD MOCK");
	       System.out.println("5. LOGOUT");
	       System.out.println();
	       System.out.println("ENTER YOUR OPTION :  ");
	       switch(new java.util.Scanner(System.in).nextInt())
	       {
	       case 1:{
	    	   addStudent();
	    	   break;
	       }
	       case 2:{
	    	   updateStudent();
	    	   break;
	       }
	       case 3:{
	    	   viewAllStudent();
	    	   break;
	       }
	       case 4:{
	    	   addMock();
	    	   break;
	       }
	       default:{
	    	   System.out.println("INVALID OPTION");
	       }
	       }
		 }
	 }
	 public static void addMock()
	 {
		 
	 }
	 public static void viewAllStudent()
	 {
		 System.out.println();
		 if(arr[0]== null)
		 {
			 System.out.println("NO DATA FOUND");
			 return;
		 }
		 System.out.println("1. MOCK BASED SUBJECT");
		 System.out.println("2. YOP");
		 System.out.println("3. Criteria");
		 System.out.println();
		 System.out.print("ENTER  AN OPTION  :  ");
		 switch(new Scanner(System.in).nextInt())
		 {
		 case 1:{
			 displayStudentMock();
			 break;
		 }
		 case 2:{
			 displayStudentYop();
			 break;
		 }
		 case 3:{
			 displayStudentCriteria();
			 break;
		 }
		 default :
		 {
			 System.out.println("INVALID OPTION");
		 }
		 
		 }
	 }
	private static void displayStudentCriteria() {
		// TODO Auto-generated method stub
		
	}
	private static void displayStudentYop()
	{
		System.out.println("ENTER THE COURSE " );
		String course = new Scanner(System.in).nextLine();
		Student[]dup = new Student[arr.length];
		int dupIndx = 0;
		for(Student ele :arr)
		{
			if(ele==null)
				break;
			Education[] arrEdu = ele.getEducationDetails();
			if(arrEdu[ele.getEduIndx()].equals(course))
			{
				dup[dupIndx++] = ele;
			}
		}
		sortStudentYopDesc(dup,dupIndx);
		for(Student ele : dup)
		{
			if(ele == null)
			break;
			System.out.println(ele);
		}
		
	}
	public static void sortStudentYopDesc(Student[] dup,int dupIndx)
	{
		if(dupIndx -1 ==0)
			return;
		for(int i =0;i<dupIndx-1;i++)
		{
			for(int j = i+1;j<dupIndx-1;j++)
			{
				Education[] obj1 = arr[i].getEducationDetails();
				Education[] obj2 = arr[j].getEducationDetails();
				if(obj1[dup[i].getEduIndx()].getYop()<obj2[dup[j].getEduIndx()].getYop())
				{
					Student temp = dup[i];
					dup[i] = dup[j];
					dup[j] = temp;
				}

				
			}
		}
	}
	private static void displayStudentMock() 
	{
		System.out.println("ALL STUDENT BASED MOCK");
		for(Student ele : arr)
		{
			if(ele == null)
				break;
			System.out.println(ele);
		}
		
	}
	public static void updateStudent()
	{
		
	}
	public  static void addStudent()
	{
		System.out.println("ADD STUDENT DETAILS");
		System.out.println();
		System.out.print("NAME :  ");
		String name = new Scanner(System.in).nextLine();
		System.out.print("Email :  ");
		String emailId = new Scanner(System.in).nextLine();
		System.out.print("Contact :  ");
		long contact = new Scanner(System.in).nextLong();
		System.out.print("Address :  ");
		Address address = addAddress();
		Student student = new Student(name,emailId,contact,address);
		arr[indx++] = student;
	}
	public static Address addAddress()
	{
		System.out.println("Address Details");
		System.out.println();
		System.out.println("AREA : ");
		String area = new Scanner(System.in).nextLine();
		System.out.println("City : ");
		String city = new Scanner(System.in).nextLine();
		System.out.println("State : ");
		String state = new Scanner(System.in).nextLine();
		System.out.println("Pincode : ");
		int pincode = new Scanner(System.in).nextInt();
		return new Address(area,city,state,pincode);
	}
}
