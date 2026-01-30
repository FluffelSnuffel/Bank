package carela4;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Transaction {
	private final String dateTime;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    
    /**
     * class constructor
     * @param amount - contains the amount that effects the transaction
     * @param balanceAfter - contains the balance after transaction was done
     */
    public Transaction(BigDecimal amount, BigDecimal balanceAfter) {
        // create and save the format for the transaction
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // get current date and time
        LocalDateTime now = LocalDateTime.now();
        // format date and time as a single string
        this.dateTime = now.format(formatter);

        // assign amount
        this.amount = amount;
        //assign balance after transaction
        this.balanceAfter = balanceAfter;
    }
    
    /**
     * convert transaction data to string
     * @return all transaction data as string
     */
    public String toString() {
    	//get correct format (SEK)
        NumberFormat formatCurrency = NumberFormat.getCurrencyInstance(Locale.of("sv", "SE"));
        //set max two decimals to format
        formatCurrency.setMaximumFractionDigits(2);
        //create string in correct format containing the amount
        String formattedAmount = formatCurrency.format(amount);
        //create string in correct format containing the balance after transaction
        String formattedBalance = formatCurrency.format(balanceAfter);
        //return one string containing date, time, amount and balance
        return dateTime + " " + formattedAmount + " Saldo: " + formattedBalance;
    }

	/**
	 * get amount
	 * @return amount
	 */
    public BigDecimal getAmount() { 
    	return amount;
    }
    
	/**
	 * get new balance
	 * @return balanceAfter
	 */
    public BigDecimal getBalanceAfter() {
    	return balanceAfter;
    }

}
