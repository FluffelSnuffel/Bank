package carela4;
import java.math.BigDecimal;


/** 
 * @author Caroline Elsass, carela-04        
 */

public class SavingsAccount extends Account {
	private static final String accountType = "Sparkonto";
	private static final BigDecimal interestRate = new BigDecimal("0.024");
	private static final BigDecimal withdrawalFeePercent = new BigDecimal("2.0");
	private boolean firstWithdrawalDone = false;
	
	
	/**
	 * class constructor
	 * @param freeAccountNumber - contains the next free account number to be used
	 */
	public SavingsAccount(int freeAccountNumber) {
		//super refers to the parent class (Account) of the current class (SavingsAccount)
		super(freeAccountNumber);
	}
	/**
	 * get account type (Sparkonto)
	 * @return accountType.
	 */
	public String getAccountType() {
		return accountType;
	}
	
	/**
	 * withdraw from account
	 * @param toRemove - contains the amount to withdraw from account
	 * @return withdrawCheck
	 */
	public boolean withdrawalFromAccount(int toRemove) {
		// create boolean to store if withdrawal was successful
	    boolean withdrawCheck = false;
	    //convert and store withdrawal amount in correct form (BigDecimal)
	    BigDecimal withdrawAmount = new BigDecimal(toRemove);
	    //create and assign 0 to fee
	    BigDecimal fee = BigDecimal.ZERO;
	    //check if first withdrawal has been done
	    if (firstWithdrawalDone) {
	    	//give value to fee if this is not the first withdrawal
	        fee = withdrawAmount.multiply(withdrawalFeePercent).divide(new BigDecimal("100"));
	    }
	    //store the total amount to withdraw including fee
	    BigDecimal totalDeduction = withdrawAmount.add(fee);
	    //check if balance is bigger than amount to remove including fee
	    if (getBalanceValue().compareTo(totalDeduction) >= 0) {
	    	//remove amount from balance
	        decreaseBalance(totalDeduction);
	        //set boolean to true (first withdrawal has been done)
	        firstWithdrawalDone = true;
	        //add withdrawal to transaction history list in parent class (Account)
	        addTransaction(totalDeduction.negate());
	        //set boolean to true (withdrawal was successful)
	        withdrawCheck = true;
	    }
	    //return if withdrawal was successful or not
	    return withdrawCheck;
	}
	
	/**
	 * calculate the account interest
	 * @return the calculate interest.
	 */
	public BigDecimal interestCalculation() {
		//return balance multiplied with interest rate
		return getBalanceValue().multiply(interestRate);
	}
	
	/**
	 * get interest
	 * @return interest as string
	 */
	public String getInterestRate() {
	    return "2,4 %";
	}

}
