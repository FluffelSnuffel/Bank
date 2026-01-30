package carela4;
import java.math.BigDecimal;

/** 
 * @author Caroline Elsass, carela-04        
 */

public class CreditAccount extends Account {
	private static String accountType = "Kreditkonto";
	private BigDecimal maxCredit = new BigDecimal("-5000.00");
	
	/**
	 * class constructor
	 * @param freeAccountNumber - contains the next free account number to be used
	 */
	public CreditAccount(int freeAccountNumber) {
		//super refers to the parent class (Account) of the current class (CreditAccount)
		super(freeAccountNumber);
	}
	
	/**
	 * do withdrawal from account
	 * @param toRemove - contains the amount to remove
	 * @return withdrawCheck
	 */
	public boolean withdrawalFromAccount(int toRemove) {
		//boolean to check if withdraw was possible
		boolean withdrawCheck = false;
		// change and save amount to withdraw as BigDecimal
	    BigDecimal withdrawAmount = new BigDecimal(toRemove);
	    //calculates and saves the new balance after withdrawing
	    BigDecimal totalAfter = getBalanceValue().subtract(withdrawAmount);

	    // Check if the new amount is above or equal to 0
	    if (totalAfter.compareTo(maxCredit) >= 0) {
	    	//set balance to new amount
	    	setBalance(totalAfter);
	        //add transaction to list as positive number
	        addTransaction(withdrawAmount.negate());
	        //set boolean to true
	        withdrawCheck = true;
	    }
	    //return withdrawing result
	    return withdrawCheck;
	}
	
	/**
	 * get account type (Kreditkonto)
	 * @return accountType.
	 */
	public String getAccountType() {
		return accountType;
	}
	
	
	/**
	 * calculate interest depending on balance
	 * @return balance and interest rate depending on balance value
	 */
	public BigDecimal interestCalculation() {
		//check if balance is bellow 0
		if (getBalanceValue().compareTo(BigDecimal.ZERO) < 0) {
			//add 5% interest
	        return getBalanceValue().multiply(new BigDecimal("0.05"));
	    } else {
	    	//add 1.1% interest
	        return getBalanceValue().multiply(new BigDecimal("0.011"));
	    }
	}
	
	/**
	 * get interest
	 * @return interest rate as string
	 */
	public String getInterestRate() {
	    // return only the fixed interest rate percentage depending on balance
	    if (getBalanceValue().compareTo(BigDecimal.ZERO) < 0) {
	    	// negative balance = 5%
	        return "5 %"; 
	    } else {
	    	 // positive or zero balance = 1.1%
	        return "1,1 %";
	    }
	}
}
