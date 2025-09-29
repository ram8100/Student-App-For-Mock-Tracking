import java.util.*;
public class Mock 
{
	    private String subject;
	    private String trainer;
	    private String date;
	    private String rating;
	    private String batchCode;

	    Mock(String subject, String trainer, String date, String rating,String batchCode) 
	    {   super();
	        this.subject = subject;
	        this.trainer = trainer;
	        this.date = date;
	        this.batchCode = batchCode;
	        this.rating = rating;
	    }
        @Override
	    public String toString() {
	        return "Mock [subject= " + subject + ", trainer= " + trainer + ", Date= " + date + ", Rating= " + rating + ", batchCode= " + batchCode + "]";
	    }

}