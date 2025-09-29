import java.util.*;
public class Address {

	private String area;
    private String city;
    private String state;
    private int pincode;

    Address(String area, String city, String state, int pincode) {
    	super();
        this.area = area;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public String toString() {
    	return "Address [ area= " + area + ", City= " + city + ", State= " + 
    			 state + ", pincode= " + pincode + "]";     
    }

}
