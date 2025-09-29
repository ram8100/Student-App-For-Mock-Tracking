import java.util.*;
public class Education {
	private String course;
    private String university;
    private int yop;
    private double cgpa;

    Education(String course, String university, int yop, double cgpa) 
    {   super();
        this.course = course;
        this.university = university;
        this.yop = yop;
        this.cgpa = cgpa;
    }
    public int getYop()
    {
    	return yop;
    }
    public String getCourse()
    {
    	return course;
    }

    public String toString() {
        return "Education [ course= " + course + ", university= " + university + ", YOP= " + yop + ", Cgpa= " + cgpa + "]";
    }
}