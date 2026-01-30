package carela4;
import java.util.ArrayList;
import java.util.List;

/** 
 * @author Caroline Elsass, carela-04        
 */

public class Costomer {
	private String firstName;
	private String lastName;
	private String socialSecurityNumber;
	private ArrayList<Account> myAccount;
	
	/**
	 * class constructor
	 * @param fName - holds a string used as first name
	 * @param lName - holds a string used as surname
	 * @param socialNr - holds a string used for social security number
	 * assign all variables to the user input.
	 */
	public Costomer(String fName, String lName, String socialNr){
		firstName = fName;
		lastName = lName;
		socialSecurityNumber = socialNr;
		myAccount = new ArrayList<Account>();
	}
	
	/**
	 * assign new names to costumer
	 * @param newFirstName - holds a string representing a new first name
	 * @param newLastName - holds a string representing a new surname
	 */
	public void changeName(String newFirstName, String newLastName) {
		//if first name is not empty, assign new name
		if(!newFirstName.equals("")) {
			firstName = newFirstName;
		}
		//if last name is not empty, assign new name
		if(!newLastName.equals("")) {
			lastName = newLastName;
		}

	}
	
	/**
	 * get costumers first name
	 * @return first name.
	 */
	public String getFirstName() {
		return firstName;
	}
	
	/**
	 * get costumers last name
	 * @return last name.
	 */
	public String getLastName() {
		return lastName;
	}
	
	/**
	 * get costumers socialSecurityNumber
	 * @return socialSecurityNumber.
	 */
	public String getSocialSecurityNumber() {
		return socialSecurityNumber;
	}
	
	/**
	 * get costumers account
	 * @return myAccount.
	 */
	public List<Account> getAccounts(){
		return List.copyOf(myAccount);
	}
	
	/**
	 * set costumers account
	 * @param newValues - is a list of accounts
	 */
	public void setAccounts(List<Account> newValues){
		//assign new values to myAccount list. 
		myAccount = new ArrayList<>(newValues);
	}
}
