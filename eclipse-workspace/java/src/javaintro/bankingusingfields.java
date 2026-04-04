package javaintro;
public class bankingusingfields {
	//instance variables
    int accountnumber;
    double balance;
    String accountholdername;
    //static variables
    static String branch;
    static String bankname;
    void displayDetails() {
    	System.out.println("accountnumber = "+accountnumber);
    	System.out.println("balance = "+balance);
    	System.out.println("accountholdername = "+accountholdername);
    	System.out.println("branch = "+branch);
    	System.out.println("bankname = "+bankname);
    	
    }
    public static void main(String[] args) {	
    	bankingusingfields b1 = new bankingusingfields();
    	b1.accountnumber=0001;
    	b1.balance=1000;
    	b1.accountholdername="dudu";
    	branch="main branch";
    	bankname="bank of india";
    	b1.displayDetails();
    	System.out.println("***************************");
    
        bankingusingfields b2 = new bankingusingfields();
	    b2.accountnumber=0002;
	    b2.balance=2000;
	    b2.accountholdername="bubu";
	    b2.displayDetails();
	    System.out.println("***************************");
	    
	    bankingusingfields b3 = new bankingusingfields();
	    b3.accountnumber=0003;
	    b3.balance=2000;
	    b3.accountholdername="bhar";
	    b3.displayDetails();
	    System.out.println("***************************");
	    
	    bankingusingfields b4 = new bankingusingfields();
	    b4.accountnumber=0004;
	    b4.balance=1000;
	    b4.accountholdername="butta";
	    b4.displayDetails();
	    
    }
   
	}
		


