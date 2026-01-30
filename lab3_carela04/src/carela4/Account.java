
package carela4;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** 
 * @author Caroline Elsass, carela-04        
 */

public abstract class Account {
	private BigDecimal balance = new BigDecimal("0.00");
	private int accountNumber = 0;
	private List<Transaction> transactions = new ArrayList<>();
	
	
	/**
	 * class constructor
	 * @param freeAccountNumber - holds the next free account number to be used
	 */
	public Account(int freeAccountNumber) {
		// assign account number to account variable.
		accountNumber = freeAccountNumber;
	}
	
	/**
	 * add transactions to list
	 * @param amountChanged - holds the amount that is being eater added or withdrawn from account
	 */
	protected void addTransaction(BigDecimal amountChanged) {
		//add transaction to list
	    transactions.add(new Transaction(amountChanged, balance));
	}

	
	/**
	 * deposit into account (insert money)
	 * @param toAdd - holds the amount to add into account
	 */
	public void depositIntoAccount(int toAdd){
		// Save amount to add
		BigDecimal amount = new BigDecimal(toAdd);
		//add amount to balance
        balance = balance.add(amount);
        //save the transaction history
        transactions.add(new Transaction(amount, balance));
	}
	
	/**
	 * return list of all transactions
	 * @return copy of transactions list
	 */
	public List<Transaction> getTransactions(){
		// return a copy of transaction list
		return List.copyOf(transactions);
	}

	/**
	 * get account number
	 * @return the accountNumber.
	 */
	public int getAccountNumber() {
		return accountNumber;
	}

	/**
	 * get balance in SEK format
	 * @return the tempBalance.
	 */
	public String getBalace() {
		//create formatCurrency and assign swedish currency form.
		NumberFormat formatCurrency = NumberFormat.getCurrencyInstance(Locale.of("SV", "SE"));
		//create tempBalance and assign balance with formatCurrency.
		String tempBalance = formatCurrency.format(balance);
		
		return tempBalance;
	}
	
	/**
	 * increase balance
	 * @param amount - holds amount to add into balance
	 */
    protected void increaseBalance(BigDecimal amount) {
    	//add amount to current balance
        balance = balance.add(amount);
    }
    
	/**
	 * set balance
	 * @param newBalance - holds a new balance used to replace the old balance
	 */
    protected void setBalance(BigDecimal newBalance) {
    	//change the balance to new balance
        balance = newBalance;
    }

	/**
	 * decrease balance
	 * @param amount - holds the amount to remove from balance
	 * @return true if balance was successfully decreased else return false
	 */
    protected boolean decreaseBalance(BigDecimal amount) {
    	//holds result of subtraction 
    	boolean decreaseCheck = false;
    	//check if balance is bigger than amount (the total is bigger than 0)
        if (balance.compareTo(amount) >= 0) {
        	//subtract amount
            balance = balance.subtract(amount);
            //set check to true
            decreaseCheck = true;
        }
        // return  result of subtraction
        return decreaseCheck;
    }
	
	/**
	 * return balance
	 * @return balance.
	 */
    protected BigDecimal getBalanceValue() {
    	// return balance
        return balance;
    }
	
	/**
	 * get interest value from child class
	 * @Override
	 */
	public abstract String getInterestRate();
	
	/**
	 * get account type from child class
	 * @Override
	 */
	public abstract String getAccountType();
	/**
	 * calculate the account interest in the child class
	 * @Override
	 */
	public abstract BigDecimal interestCalculation();
	
	/**
	 * withdraw from account is done in the child classes
	 * @Override
	 * @param toRemove - holds the amount to remove from balance
	 */
	public abstract boolean withdrawalFromAccount(int toRemove);
}
