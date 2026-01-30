package carela4;
import java.text.NumberFormat;
import java.util.*;

/** 
 * @author Caroline Elsass, carela-04        
 */

public class BankLogic {
	private ArrayList<Costomer> allCostomers;
	private int accountNumber;
	
	/**
	 * class constructor
	 * assign accountNumber to the first account value.
	 */
	public BankLogic(){
		allCostomers = new ArrayList<Costomer>();
		accountNumber = 1001;
	}
	
	/**
	 * create new costumer
	 * @param firstName - is a string holding a name
	 * @param lastName - is a string holding a name
	 * @param socialSecurityNumber - is a string that holds a social security number.
	 * @return costomerAdded - if costumer is added to list(true) or if costumer already exists(false)
	 */
	public boolean createCustomer(String firstName, String lastName, String socialSecurityNumber) {
		// is changed to false if costumer already exists.
		boolean costomerAdded = true;
		//holds new costumer information.
		Costomer newCostomer = new Costomer(firstName,lastName, socialSecurityNumber);
		// if no costumers exists
		if(allCostomers.size() == 0) {
			//add costumer to ArrayList
			allCostomers.add(newCostomer);
			costomerAdded = true;
		}
		//if any costumer exists in arrayList
		else {
			//loop thru all costumers in list
			for(int i = 0; i < allCostomers.size(); i++) {
				//temp holds the current costumers social security number.
				String temp = allCostomers.get(i).getSocialSecurityNumber();
				// check if the new costumer has the same social security number as the current costumer in list
				if(temp.equals(socialSecurityNumber)) {
					//set costomerAdded to false, because costumer already exists.
					costomerAdded = false;
					break;
				}
			}
			// if costomerAdded is true
			if(costomerAdded == true) {
				//add the new costumer to list
				allCostomers.add(newCostomer);
			}
		}
		return costomerAdded;
	}
	
	/**
	 * get all costumers information
	 * @return the costomerList.
	 */
	public List<String> getAllCustomers() {
		// create arrayList of costumers to store return value.
		List<String> costomerList = new ArrayList<>();
		// allocate string to store multiple lines of information in one string.
		String costomerString;
		
		//loop thru all costumers
		for(int i = 0; i < allCostomers.size(); i++) {
			//store all costumer information (socialNumber and name) in one string.
			costomerString = allCostomers.get(i).getSocialSecurityNumber() + " " + allCostomers.get(i).getFirstName() + " " + allCostomers.get(i).getLastName();
			//add string to list
			costomerList.add(costomerString);
		}
		//return list of costumers.
		return costomerList;
	}
	
	/**
	 * get a costumers information
	 * @param pNo - holds a string of numbers representing social security number
	 * @return the costumer.
	 */
	public List<String> getCustomer(String pNo){
		//allocate costumer list.
		List<String> costumer = new ArrayList<>();
		//allocate tempCostomer.
		String tempCostomer;
		
		//call function to find costumer index with correct social security number. 
		int pNoIndex = findPnoIndexInList(pNo);
		//check if valid index was found
		if(pNoIndex >= 0) {
			//save costumer information in string (IDnumber and name)
			tempCostomer = allCostomers.get(pNoIndex).getSocialSecurityNumber() + " " +allCostomers.get(pNoIndex).getFirstName() + " " + allCostomers.get(pNoIndex).getLastName();
			//add String costumer to list
			costumer.add(tempCostomer);
			
			//check if that costumer has any accounts
			if(allCostomers.get(pNoIndex).getAccounts().size() > 0) {
				//loop thru accounts
				for(int j = 0; j < allCostomers.get(pNoIndex).getAccounts().size(); j++) {
					// save account information in string
					tempCostomer = Integer.toString(allCostomers.get(pNoIndex).getAccounts().get(j).getAccountNumber()) + " " 
				+ allCostomers.get(pNoIndex).getAccounts().get(j).getBalace() + " "
				+ allCostomers.get(pNoIndex).getAccounts().get(j).getAccountType() + " "
				+ allCostomers.get(pNoIndex).getAccounts().get(j).getInterestRate();
					// add string to list
					costumer.add(tempCostomer);
				}
			}
		}
		// if costumer was not found, return null
		if(costumer.isEmpty()) {
			return null;
		}
		//return complete list of costumer information.
		return costumer;
	}

	/**
	 * change costumers name
	 * @param name - is a string holding a name
	 * @param surname - is a string holding a name
	 * @param pNo - is a string that holds a social security number.
	 * @return true if costumers name was changed, else false if name was not changed
	 */
	public boolean changeCustomerName(String name, String surname, String pNo) {
		//call function to find costumers index in arrayList via social security number
		int pNoIndex = findPnoIndexInList(pNo);
		//check if index is valid
		if(pNoIndex >= 0) {
			//if new first and last name is empty
			if(name.equals("")&&surname.equals("")) {
				return false;
			}
			else {
				//call change name function from costumer class and return true.
				allCostomers.get(pNoIndex).changeName(name, surname);
				return true;
			}
		}
		//will return false if index is incorrect
		return false;
	}

	/**
	 * create new savings account
	 * @param pNo - is a string that holds a social security number.
	 * @return the new account number or -1.
	 */
	public int createSavingsAccount(String pNo) {
		//call function to find costumers index in arraylist via social security number
		int pNoIndex = findPnoIndexInList(pNo);
		//check if index is valid
		if(pNoIndex >= 0) {
			
			// create and assign new account list the same values as the original
			List<Account> accountCopy = new ArrayList<>(allCostomers.get(pNoIndex).getAccounts());
			//add new account to new list
			accountCopy.add(new SavingsAccount(accountNumber));
			//call costumer function to set new values to account list
			allCostomers.get(pNoIndex).setAccounts(accountCopy);
			//increase total number of accounts
			accountNumber++;
			
			//return the account number -1 to get account number of the one we created
			return accountNumber -1;
		}
		return -1;
	}
	
	/**
	 * create new credit account
	 * @param pNo - is a string that holds a social security number.
	 * @param accountCopy - is an arrayList containing a copy of the costumers accounts
	 */
	public int createCreditAccount(String pNo) {
	    // find the customer's index via social security number
	    int pNoIndex = findPnoIndexInList(pNo);
	    
	    // check if valid index
	    if(pNoIndex >= 0) {
	        // create a copy of the customer's account list
	        List<Account> accountCopy = new ArrayList<>(allCostomers.get(pNoIndex).getAccounts());
	        // add new credit account to the list
	        accountCopy.add(new CreditAccount(accountNumber));
	        // update the customer's accounts
	        allCostomers.get(pNoIndex).setAccounts(accountCopy);
	        // increase total number of accounts
	        accountNumber++;
	        //return the account number -1 to get account number of the one we created
	        return accountNumber - 1;
	    }
	    
	    // return -1 if customer not found
	    return -1;
	}
	
	/**
	 * get account information
	 * @param pNo - is a string that holds a social security number.
	 * @param accountId - is an int holding the id number of a account
	 * @return info if costumer is found, else null
	 */
	public String getAccount(String pNo, int accountId) {
		//allocate info
		String info;
		//call function to find account index via social security number and accountId
		int accountIndex = findIndexInList(pNo, accountId);
		//check if account index is valid
		if(accountIndex >= 0) {
			// call function to get costumer index
			int pNoIndex = findPnoIndexInList(pNo);
			//assign account information to one string
			info = Integer.toString(accountId) + " "
					+ allCostomers.get(pNoIndex).getAccounts().get(accountIndex).getBalace() + " "
					+ allCostomers.get(pNoIndex).getAccounts().get(accountIndex).getAccountType() + " "
					+ allCostomers.get(pNoIndex).getAccounts().get(accountIndex).getInterestRate();
			return info;
		}
		return null;
	}

	/**
	 * deposit money into account
	 * @param pNo - is a string that holds a social security number.
	 * @param accountId - is an int holding the id number of a account
	 * @param amount - is an int holding the amount to deposit into account
	 * @return true if successful or false if failed.
	 */
	public boolean deposit(String pNo, int accountId, int amount) {
		// check if amount is valid
	    if (amount <= 0) {
	    	return false;
	    }
	    // Find the customer index
	    int pNoIndex = findPnoIndexInList(pNo);
	    //Check if customer index is valid
	    if (pNoIndex < 0) {
	    	return false;
	    }
	    // Find the account index
	    int accountIndex = findIndexInList(pNo, accountId);
	    //Check if the account index is valid
	    if (accountIndex < 0) {
	    	return false;
	    }
	    //Deposit into the account
	    allCostomers.get(pNoIndex).getAccounts().get(accountIndex).depositIntoAccount(amount);
	    return true;
	}
	
	/**
	 * withdraw from account
	 * @param pNo - is a string that holds a social security number.
	 * @param accountId - is an int holding the id number of a account
	 * @param amount - is an int holding the amount to withdraw from account
	 * @return transactionSuccses.
	 */
	public boolean withdraw(String pNo, int accountId, int amount) {
		// check if amount is valid
	    if (amount <= 0) {
	    	return false;
	    }

	    // find the customer index
	    int pNoIndex = findPnoIndexInList(pNo);
	    //check if customer index is valid 
	    if (pNoIndex < 0) {
	    	return false;
	    }

	    // find the account index for this customer
	    int accountIndex = findIndexInList(pNo, accountId);
	  //check if account index is valid
	    if (accountIndex < 0) {
	    	return false;
	    }

	    //withdraw from the account object, returns true if successful, false if not
	    return allCostomers.get(pNoIndex).getAccounts().get(accountIndex).withdrawalFromAccount(amount);
	}
	
	/**
	 * close account
	 * @param pNo - is a string that holds a social security number.
	 * @param accountId - is an int holding the id number of a account
	 * @return interest.
	 */
	public String closeAccount(String pNo, int accountId) {
		// allocate interest
		String interest;
		//call function to find account index
		int accountIndex = findIndexInList(pNo, accountId);
		//check if account index is valid
		if(accountIndex >= 0) {
			//call function to find costumer index
			int pNoIndex = findPnoIndexInList(pNo);

			//create and assign new account list the same values as the old account list
			List<Account> accountCopy = new ArrayList<>(allCostomers.get(pNoIndex).getAccounts());
			//allocate and assign format
			NumberFormat formatCurrency = NumberFormat.getCurrencyInstance(Locale.of("SV", "SE"));
			//set max two digits to format
			formatCurrency.setMaximumFractionDigits(2);
			//assign format to interest and save as string
			String intrestCal = formatCurrency.format(accountCopy.get(accountIndex).interestCalculation());
			//save account information to string
			interest = Integer.toString(accountId) + " " 
					+ accountCopy.get(accountIndex).getBalace() + " "
					+ accountCopy.get(accountIndex).getAccountType() + " "
					+ intrestCal;
			//remove the account
			accountCopy.remove(accountIndex);
			//set old account to the new account values
			allCostomers.get(pNoIndex).setAccounts(accountCopy);
			//return string of interest (and account information on the closed account)
			return interest;
		}
		//if account was not found return null
		return null;
	}

	/**
	 * remove a costumer
	 * @param pNo - is a string that holds a social security number.
	 * @return costumer if successful or null if failed
	 */
	public List<String> deleteCustomer(String pNo){
		//call function to get costumer index via social security number
		int costomerIndex = findPnoIndexInList(pNo);
		//check if costumer index is valid
		if(costomerIndex >= 0) {
			// allocate list to contain information about the costumer that will be deleted
			List<String> costomer = new ArrayList<>();

			//create and assign new account list old account list information
			List<Account> accountCopy = new ArrayList<>(allCostomers.get(costomerIndex).getAccounts());
			// save all costumer information in one string
			String costomerInfo = pNo + " " + allCostomers.get(costomerIndex).getFirstName() + " " + allCostomers.get(costomerIndex).getLastName();
			// add costumer string to list
			costomer.add(costomerInfo);
			//allocate and assign the format
			NumberFormat formatCurrency = NumberFormat.getCurrencyInstance(Locale.of("SV", "SE"));
			//set format to max 2 decimals
			formatCurrency.setMaximumFractionDigits(2);
			//allocate interest string
			String intrestCal;
			//loop thru all accounts for this costumer
			for(int j = 0; j < accountCopy.size(); j++) {
				// calculate and format the interest
				intrestCal = formatCurrency.format(accountCopy.get(j).interestCalculation());
				//add the account information to the list
				costomer.add(accountCopy.get(j).getAccountNumber() + " " + accountCopy.get(j).getBalace() + " " 
			+ accountCopy.get(j).getAccountType() + " " + intrestCal);
				
			}
			// remove the costumer
			allCostomers.remove(costomerIndex);
			//return the list of costumer information about the deleted costumer
			return costomer;
		}
		// if customer index is invalid return null
		return null;
	}
	
	/**
	 * find costumer index
	 * @param pNo - is a string that holds a social security number.
	 * @return index of costumer with matching social security numbers 
	 */
	private int findPnoIndexInList(String pNo) {
		//loop thru all costumers
		for(int i = 0; i < allCostomers.size(); i++) {
			//if costumer on current index has the same social security number as input
			if(allCostomers.get(i).getSocialSecurityNumber().equals(pNo)) {
				//return index
				return i;
			}
		}
		//if index was not found return -1 (out of bounds)
		return -1;
	}

	/**
	 * find account index
	 * @param pNo - is a string that holds a social security number.
	 * @param accountId - is an int holding the id number of a account
	 * @return index of account with matching social security numbers and accountId
	 */
	private int findIndexInList(String pNo, int accountId) {
		//call function to find costumer index
		int costomerIndex = findPnoIndexInList(pNo);
		//check if costumer index is valid
		if(costomerIndex >= 0) {
			//loop thru all accounts of that costumer
			for(int i = 0; i < allCostomers.get(costomerIndex).getAccounts().size(); i++) {
				//check if accountId matches any of that costumers accountIds
				if(allCostomers.get(costomerIndex).getAccounts().get(i).getAccountNumber() == accountId) {
					//return index if found
					return i;
				}
			}
		}
		//return -1 if costumer index is invalid (-1 out of bounds)
		return -1;
	}
	
	/**
	 * get all transactions for a specific account of a customer
	 * @param pNo - is a string that holds a social security number.
	 * @param accountId - is an int holding the id number of a account
	 * @return list of transaction strings, or null if customer or account is not found
	 */
	public List<String> getTransactions(String pNo, int accountId) {
	    // find the customer index
	    int pNoIndex = findPnoIndexInList(pNo);
	    // check if customer index is valid
	    if (pNoIndex >= 0) {
	        // find the account index for this customer
	        int accountIndex = findIndexInList(pNo, accountId);
	        // check if account index is valid
	        if (accountIndex >= 0) {
	            // get the transactions list from the account
	            List<Transaction> transactions = allCostomers.get(pNoIndex).getAccounts().get(accountIndex).getTransactions();
	            // convert each transaction to string
	            List<String> transactionStrings = new ArrayList<>();
	            //loop thru all transactions
	            for (int i=0; i < transactions.size();i++) {
	            	//add transactions to string
	                transactionStrings.add(transactions.get(i).toString());
	            }
	            //return transaction string
	            return transactionStrings;
	        }
	    }
	    // return null if customer or account not found
	    return null;
	}
}
