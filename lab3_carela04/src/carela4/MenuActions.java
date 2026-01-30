package carela4;
import java.awt.Dimension;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * MenuActions class
 * Handles all button and menu actions for the GUI.
 * Communicates with BankLogic to perform operations.
 * Tracks whether the current mode is Private or Staff.
 * 
 * @author Caroline Elsass, carela-04
 */
public class MenuActions implements ActionListener {

    // Track whether user is in Private mode or Staff mode
    private boolean isPrivateMode = false;

    // Reference to the GUI object to manipulate views
    GUI gui;

    /**
     * Constructor
     * @param gui - GUI object to attach actions to
     */
    public MenuActions(GUI gui) {
        this.gui = gui;
    }

    /**
     * Main actionPerformed method
     * Handles all ActionEvent commands from buttons and menu items.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
    		// Get identifier string of the triggered action event
        String command = e.getActionCommand();
        // Get BankLogic object from the GUI
        BankLogic bank = gui.getBankLogic();
        
        // Activates command depending on case
        switch (command) {
            case "Staff":
            		// Set Boolean to staff mode
                isPrivateMode = false;
                // Call staff menu in GUI
                gui.showStaffButtons();
                break;

            case "Private":
            		// Set Boolean to private mode
                isPrivateMode = true;
                // Call private mode function in GUI
                gui.showPrivateMode();
                break;

            case "Create new customer":
            		// Call create customer function in GUI
                gui.showCreateCustomerForm();
                break;

            case "Get all customers information":
            		// Call show all customers function in GUI
                gui.showAllCustomers();
                break;

            case "Get customer":
                // Prompt for SSN
                String ssn = JOptionPane.showInputDialog(gui, "Enter SSN:");
                if (ssn != null) {
                		// Get customer and account information
                    List<String> data = bank.getCustomer(ssn);
                    // Show customer information
                    if (data != null) gui.showCustomer(ssn, data, false);
                    // if customer was not found, print message
                    else JOptionPane.showMessageDialog(gui, "Customer not found.");
                }
                break;

            case "Submit":
            		// Get input social security number
                String privateSSN = gui.privateSSNField.getText().trim();
                // Check if input is empty
                if (privateSSN.isEmpty()) {
                		// Show message if no input was made
                    JOptionPane.showMessageDialog(gui, "Please enter your SSN.");
                    return;
                }
                // Get customer information
                List<String> data = bank.getCustomer(privateSSN);
                // Check if information exists
                if (data != null) {
                		// Show customer and account data
                    gui.showCustomer(privateSSN, data, isPrivateMode);
                } else {
                		// else if no data was found, print message
                    JOptionPane.showMessageDialog(gui, "Customer not found.");
                }
                break;

            case "Back":
            		// If back button is pressed in staff mode, show staff menu
                if (!isPrivateMode) gui.showStaffButtons();
                // else show start page
                else gui.showStartPage();
                break;

            case "Create Customer":
            		// Call create customer function
                createCustomer();
                break;

            case "Change Name":
            		// Call change name function
                changeName();
                break;

            case "Add Savings Account":
            		// Call add Savings account
                addSavings();
                break;

            case "Add Credit Account":
            		// Call add credit account function
                addCredit();
                break;

            case "Delete Customer":
            		// Call delete customer function
                deleteCustomer();
                break;

            case "Deposit":
            		// Call deposit function
                deposit();
                break;

            case "Withdraw":
            		// Call withdraw function
                withdraw();
                break;

            case "Get Transactions":
            		// Call get transaction function
                getTransactions();
                break;

            case "Remove Account":
            		// Call remove account function
                removeAccount();
                break;

            case "Save Bank to File":
            		// Show message for jMenu item
                JOptionPane.showMessageDialog(gui, "Saving bank to file is not implemented yet.");
                break;
                
            case "Load Bank from File":
            		// Show message for jMenu item
                JOptionPane.showMessageDialog(gui, "Loading bank from file is not implemented yet.");
                break;

            case "Save Transactions":
            		// Show message for jMenu item
                JOptionPane.showMessageDialog(gui, "Saving transactions is not implemented yet.");
                break;

            default:
            		// Show message for jMenu item
                JOptionPane.showMessageDialog(gui, "Action not implemented: " + command);
        }
    }
    
    /**
     * Create a new customer from input fields
     */
    private void createCustomer() {
    		// Save input for first name
        String first = gui.firstNameField.getText().trim();
        // Save input for last name
        String last = gui.lastNameField.getText().trim();
        // Save input for social security number
        String ssn = gui.ssnField.getText().trim();
        
        // Check that all fields have input
        if (first.isEmpty() || last.isEmpty() || ssn.isEmpty()) {
        		// Show message if a field was missed
            JOptionPane.showMessageDialog(gui, "Please fill all fields.");
            return;
        }
        // Initialize boolean to identify if customer information was input correctly
        boolean success = gui.getBankLogic().createCustomer(first, last, ssn);
        // Check if input was successful and show message
        if (success) JOptionPane.showMessageDialog(gui, "Customer created!");
        // Else give fail message if customer allready exists
        else JOptionPane.showMessageDialog(gui, "Customer already exists.");

        // Clear fields and return to staff menu
        gui.firstNameField.setText("");
        gui.lastNameField.setText("");
        gui.ssnField.setText("");
        gui.showStaffButtons();
    }

    /**
     * Change current customer's name
     */
    private void changeName() {
    		// Get customer social security number
        String ssn = gui.getCurrentSSN();
        // Get bank logic 
        BankLogic bl = gui.getBankLogic();
        // Show input window and save first name input
        String newFirst = JOptionPane.showInputDialog(gui, "Enter new first name:");
        if (newFirst == null) return;
        // Show input window and save last name input
        String newLast = JOptionPane.showInputDialog(gui, "Enter new last name:");
        if (newLast == null) return;
        // Call change name function and save result
        boolean result = bl.changeCustomerName(newFirst, newLast, ssn);
        // Check if name change was a successful
        if (result) {
        		// Show successful message
            JOptionPane.showMessageDialog(gui, "Name changed successfully!");

            // Reload the customer page
            List<String> updated = bl.getCustomer(ssn);
            // Show customer information after update
            gui.showCustomer(ssn, updated, isPrivateMode);
        } else {
        		// Give fail message
            JOptionPane.showMessageDialog(gui, "Failed to change name.");
        }
    }

    /**
     * Add a new savings account to current customer
     */
    private void addSavings() {
    		// Get social security number
        String ssn = gui.getCurrentSSN();
        // Create new savings account and save the account number
        int accNo = gui.getBankLogic().createSavingsAccount(ssn);
        // Check if account was created and give message
        if (accNo != -1) JOptionPane.showMessageDialog(gui, "Savings account created: " + accNo);
        else JOptionPane.showMessageDialog(gui, "Failed to create account.");
        // Show customer information including the new account
        gui.showCustomer(ssn, gui.getBankLogic().getCustomer(ssn), isPrivateMode);
    }

    /**
     * Add a new credit account to current customer
     */
    private void addCredit() {
    		// Get social security number
        String ssn = gui.getCurrentSSN();
        // Get account number
        int accNo = gui.getBankLogic().createCreditAccount(ssn);
        // Check if account number is valid and print message
        if (accNo != -1) JOptionPane.showMessageDialog(gui, "Credit account created: " + accNo);
        else JOptionPane.showMessageDialog(gui, "Failed to create account.");
        // Show costumer information including the new account
        gui.showCustomer(ssn, gui.getBankLogic().getCustomer(ssn), isPrivateMode);
    }

    /**
     * Delete current customer
     */
    private void deleteCustomer() {
    		// Get social security number
        String ssn = gui.getCurrentSSN();
        // Delete customer
        List<String> deleted = gui.getBankLogic().deleteCustomer(ssn);
        // Check if deletion was successful and show message
        if (deleted != null) JOptionPane.showMessageDialog(gui, "Customer deleted.");
        else JOptionPane.showMessageDialog(gui, "Failed to delete customer.");
        // Show all customers list
        gui.showAllCustomers();
    }

    /**
     * Deposit money into a customer's account
     */
    private void deposit() {
        try {
        		// Get Social security number
            String ssn = gui.getCurrentSSN();

            // Account ID input
            String input = JOptionPane.showInputDialog(gui, "Account ID:");
            if (input == null || input.isBlank()) {
            		// Show error message if input was wrong
                JOptionPane.showMessageDialog(gui, "You must enter a number.");
                return;
            }
            // Get account id
            int accountId = Integer.parseInt(input);

            // Amount input
            String amountStr = JOptionPane.showInputDialog(gui, "Amount to deposit:");
            if (amountStr == null || amountStr.isBlank()) {
            		// Give error message if amount input is empty
                JOptionPane.showMessageDialog(gui, "You must enter a number.");
                return;
            }
            // Get amount to deposit
            int amount = Integer.parseInt(amountStr);

            // perform deposit
            if (gui.getBankLogic().deposit(ssn, accountId, amount))
                JOptionPane.showMessageDialog(gui, "Deposit successful.");
            else
                JOptionPane.showMessageDialog(gui, "Deposit failed.");
            // Show customer information after deposit
            gui.showCustomer(ssn, gui.getBankLogic().getCustomer(ssn), isPrivateMode);

        } catch (NumberFormatException e) {
        		// Give message if input was invalid
            JOptionPane.showMessageDialog(gui, "Invalid input.");
        }
    }

    /**
     * Withdraw money from a customer's account
     */
    private void withdraw() {
        try {
        		// Get social security number
            String ssn = gui.getCurrentSSN();

            // Ask for account id
            String input = JOptionPane.showInputDialog(gui, "Account ID:");
            // Check if input is invalid and give error message if needed
            if (input == null || input.isBlank()) {
                JOptionPane.showMessageDialog(gui, "You must enter a number.");
                return;
            }
            // Save account id
            int accountId = Integer.parseInt(input);

            // Ask for amount to withdraw
            String amountStr = JOptionPane.showInputDialog(gui, "Amount to withdraw:");
            // Check if input is invalid and give error message if needed
            if (amountStr == null || amountStr.isBlank()) {
                JOptionPane.showMessageDialog(gui, "You must enter a number.");
                return;
            }
            // Save amount
            int amount = Integer.parseInt(amountStr);

            // perform withdrawal and give message depending on result
            if (gui.getBankLogic().withdraw(ssn, accountId, amount))
                JOptionPane.showMessageDialog(gui, "Withdrawal successful.");
            else
                JOptionPane.showMessageDialog(gui, "Withdrawal failed.");
            
            // Show costumer information after withdraw
            gui.showCustomer(ssn, gui.getBankLogic().getCustomer(ssn), isPrivateMode);

        } catch (NumberFormatException e) {
        		// Give message if invalid input was given
            JOptionPane.showMessageDialog(gui, "Invalid input.");
        }
    }

    /**
     * Display transactions of a customer's account
     */
    private void getTransactions() {
        try {
        		// Get social security number
            String ssn = gui.getCurrentSSN();
            // Ask for account number
            String input = JOptionPane.showInputDialog(gui, "Account ID:");
            // If input is empty
            if (input == null || input.isBlank()) {
            		// Give error message
                JOptionPane.showMessageDialog(gui, "You must enter a number.");
                return;
            }
            // Save account number input
            int accountId = Integer.parseInt(input);
            // Get transaction history
            List<String> transactions = gui.getBankLogic().getTransactions(ssn, accountId);
            
            // Check if transaction contains information
            if (transactions != null && !transactions.isEmpty()) {
            		// Initialize new text area
                JTextArea txArea = new JTextArea();
                // Loop through transaction history for account and add them to text area
                for (String t : transactions) txArea.append(t + "\n");
                // Create scroll pane
                JScrollPane scroll = new JScrollPane(txArea);
                // Set preferred size to scroll pane
                scroll.setPreferredSize(new Dimension(350, 200));
                // Show transaction message
                JOptionPane.showMessageDialog(gui, scroll, "Transactions", JOptionPane.PLAIN_MESSAGE);
            } else {
            		// If no transactions was made on account, print message
                JOptionPane.showMessageDialog(gui, "No transactions found.");
            }
        } catch (NumberFormatException e) {
        		// If input was invalid print message
            JOptionPane.showMessageDialog(gui, "Invalid input.");
        }
    }

    /**
     * Remove an account from a customer
     * Calculates interest and updates GUI
     */
    private void removeAccount() {
        try {
        		// Get social security number
            String ssn = gui.getCurrentSSN();
            // Ask for account id
            String input = JOptionPane.showInputDialog(gui, "Account ID:");
            // Check if account id input is empty
            if (input == null || input.isBlank()) {
            		// Print message
                JOptionPane.showMessageDialog(gui, "You must enter a number.");
                return;
            }
            // Save account id
            int accountId = Integer.parseInt(input);

            // remove account and get interest info
            String interestInfo = gui.getBankLogic().closeAccount(ssn, accountId);
            	
            //Check if interest exists
            if (interestInfo != null && !interestInfo.isEmpty()) {
            		// Show message including the interest
                JOptionPane.showMessageDialog(gui, "Account removed successfully.\n" + interestInfo);
            } else {
            		// Show removing account faild message
                JOptionPane.showMessageDialog(gui, "Failed to remove account.");
            }
            
            // Show customer information after removing the account
            gui.showCustomer(ssn, gui.getBankLogic().getCustomer(ssn), isPrivateMode);

        } catch (NumberFormatException e) {
        		// If invalid information was input, show error message
            JOptionPane.showMessageDialog(gui, "Invalid input.");
        }
    }
}