package carela4;
import java.awt.Component;
import java.awt.Dimension;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;


/** 
 * GUI class for the bank application
 * Handles all Swing components and pages for Staff and Private modes.
 * @author Caroline Elsass, carela-04
 */
public class GUI extends JFrame {
    // instance of MenuActions to handle button and menu events
    private MenuActions actions;

    // text fields for customer input
    public JTextField firstNameField, lastNameField, ssnField;
    public JTextField privateSSNField;

    // main panel for switching between pages
    JPanel panel = new JPanel();

    // instance of BankLogic to interact with bank data
    BankLogic bankLogic = new BankLogic();

    // store the current SSN for private/staff customer pages
    private String currentSSN;

    /**
     * Main method to start GUI
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUI());
    }

    /**
     * GUI constructor
     * Initializes frame, menu, and shows start page.
     */
    public GUI() {
        final int FRAME_WIDTH = 400;
        final int FRAME_HEIGHT = 500;

        // set frame size
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        // set window title
        setTitle("Bank Menu");
        // set action for closing the window (exit the program completely)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // add main panel
        add(panel);

        // create actions handler
        actions = new MenuActions(this);

        // create menu bar
        createMenu();

        // show start page
        showStartPage();

        // make frame visible
        setVisible(true);
    }

    /**
     * Create menu bar with save/load options
     */
    private void createMenu() {
    		// Initialize menuBar and menu 
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        // menu items
        JMenuItem saveBankItem = new JMenuItem("Save Bank to File");
        JMenuItem loadBankItem = new JMenuItem("Load Bank from File");
        JMenuItem saveTransactionsItem = new JMenuItem("Save Transactions");

        // attach action listeners
        saveBankItem.addActionListener(actions);
        loadBankItem.addActionListener(actions);
        saveTransactionsItem.addActionListener(actions);

        // add items to menu
        menu.add(saveBankItem);
        menu.add(loadBankItem);
        menu.add(saveTransactionsItem);

        // attach menu to frame
        menuBar.add(menu);
        setJMenuBar(menuBar);
    }


    /**
     * Show the start page
     * Allows user to select Private or Staff mode.
     */
    public void showStartPage() {
    		// Empty panel
        panel.removeAll();
        // Change title
        setTitle("Bank Menu");
        // Set panel layout to box layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // Add border to panel, to center the content
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Create welcome label for start page 
        JLabel infoLabel = new JLabel("<html><div style='text-align: center;'>Welcome to the Bank Application!<br>Choose your mode:</div></html>");
        // Center the text alignment inside the label
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        // Center the label horizontal
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Add label to panel
        panel.add(infoLabel);
        // Add vertical space under label
        panel.add(Box.createVerticalStrut(30));

        // Initialize staff button
        JButton staffBtn = new JButton("Staff");
        // Center button horizontal
        staffBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Set staff identifier for the button action event
        staffBtn.setActionCommand("Staff");
        // Attaches ActionListener to button
        staffBtn.addActionListener(actions);
        // Add staff button to panel
        panel.add(staffBtn);
        // Add vertical space under button
        panel.add(Box.createVerticalStrut(10));

        // Initialize private button
        JButton privateBtn = new JButton("Private");
        // Center align button horizontal
        privateBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Set private identifier for the button action event
        privateBtn.setActionCommand("Private");
        // Attaches ActionListener to button
        privateBtn.addActionListener(actions);
        // Add button to panel
        panel.add(privateBtn);
        // Refreshes the layout
        panel.revalidate();
        // Redraw panel
        panel.repaint();
    }

    /**
     * Show staff mode buttons
     * Allows staff to create customer, view customers, or go back.
     */
    public void showStaffButtons() {
    		// Change window title
        setTitle("Bank Menu - Staff Mode");
        // Empty panel
        panel.removeAll();
        // Set panel to box layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Create buttons for staff actions
        JButton createCustomerBtn = new JButton("Create new customer");
        JButton getAllCustomersBtn = new JButton("Get all customers information");
        JButton getCustomerBtn = new JButton("Get customer");
        JButton backBtn = new JButton("Back");

        // Attach listeners
        createCustomerBtn.addActionListener(actions);
        getAllCustomersBtn.addActionListener(actions);
        getCustomerBtn.addActionListener(actions);
        // Set back button to return to start page
        backBtn.addActionListener(e -> showStartPage());

        // create array of buttons
        JButton[] buttons = { createCustomerBtn, getAllCustomersBtn, getCustomerBtn, backBtn };
        // Loop through buttons
        for (JButton btn : buttons) {
            // Align buttons left on page
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            // Add space under every button
            panel.add(Box.createVerticalStrut(10));
            // Add button to panel
            panel.add(btn);
        }
        // Refreshes the layout
        panel.revalidate();
        // Redraw panel
        panel.repaint();
    }

    /**
     * Show form for creating a new customer
     */
    public void showCreateCustomerForm() {
    		// Empty panel
        panel.removeAll();
        // Set layout to box layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // Add border (make space so content does not touch the edges)
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Create label for first name
        JLabel firstNameLabel = new JLabel("First Name:");
        // Left align label
        firstNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Create text field for first name input (15 is the textField size horizontal)
        firstNameField = new JTextField(15);
        // Prevents the text field from stretching beyond its preferred width, when using BoxLayout
        firstNameField.setMaximumSize(firstNameField.getPreferredSize());
        //Left align text field 
        firstNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create label for last name
        JLabel lastNameLabel = new JLabel("Last Name:");
        // Left align label
        lastNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Create text field for last name input (15 is the textField size horizontal)
        lastNameField = new JTextField(15);
        // Prevents the text field from stretching beyond its preferred width, when using BoxLayout
        lastNameField.setMaximumSize(lastNameField.getPreferredSize());
        //Left align text field 
        lastNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create label
        JLabel ssnLabel = new JLabel("SSN:");
        // Left align label
        ssnLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Create text field for social security number input (15 is the textField size horizontal)
        ssnField = new JTextField(15);
        // Prevents the text field from stretching beyond its preferred width, when using BoxLayout
        ssnField.setMaximumSize(ssnField.getPreferredSize());
        //Left align text field 
        ssnField.setAlignmentX(Component.LEFT_ALIGNMENT);

        // submit button
        JButton submitBtn = new JButton("Create Customer");
        // Left align button
        submitBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Attach listener
        submitBtn.addActionListener(actions);

        // add components to panel with spacing
        panel.add(Box.createVerticalStrut(10));
        panel.add(firstNameLabel);
        panel.add(firstNameField);
        panel.add(Box.createVerticalStrut(10));

        panel.add(lastNameLabel);
        panel.add(lastNameField);
        panel.add(Box.createVerticalStrut(10));

        panel.add(ssnLabel);
        panel.add(ssnField);
        panel.add(Box.createVerticalStrut(20));

        panel.add(submitBtn);
        panel.add(Box.createVerticalGlue());

        // Refreshes the layout
        panel.revalidate();
        // Redraw panel
        panel.repaint();
    }

    /**
     * Show all customers in a text area
     */
    public void showAllCustomers() {
    		// Change window title
        setTitle("Bank Menu - Staff - All Customers");
        // Empty panel
        panel.removeAll();
        // Set panel layout to box layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // Add border
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // get all customers from BankLogic
        List<String> customers = bankLogic.getAllCustomers();

        // if no customers exist
        if (customers.isEmpty()) {
        		// Create label
            JLabel emptyLabel = new JLabel("No customers found.");
            // left align label
            emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            // Add label to panel
            panel.add(emptyLabel);
        } else {
            // display customers in a scrollable text area
        		// Create text area
            JTextArea textArea = new JTextArea();
            // Make text area non editable
            textArea.setEditable(false);
            // Left align text area
            textArea.setAlignmentX(Component.LEFT_ALIGNMENT);
            // Add each customer to text area, one per line
            for (String customer : customers) textArea.append(customer + "\n");
            // Initialize scroll pane
            JScrollPane scrollPane = new JScrollPane(textArea);
            // Align scroll pane to left in panel
            scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
            // Set preferred size to the scroll pane
            scrollPane.setPreferredSize(new Dimension(350, 300));
            panel.add(scrollPane);
        }

        // Initialize back button
        JButton backBtn = new JButton("Back");
        // Left align the button
        backBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Add action listener
        backBtn.addActionListener(actions);
        // Add space under box
        panel.add(Box.createVerticalStrut(10));
        // Add back button
        panel.add(backBtn);
        
        // Refreshes the layout
        panel.revalidate();
        // Redraw panel//
        panel.repaint();
    }

    /**
     * Show customer details
     * @param ssn - customer's SSN
     * @param data - list of customer information
     * @param isPrivate - true if private mode, false if staff mode
     */
    public void showCustomer(String ssn, List<String> data, boolean isPrivate) {
    		// Empty panel
        panel.removeAll();
        // Save social security number
        currentSSN = ssn;
        // Change window title
        setTitle("Bank Menu - Customer");
        
        // Set layout to box layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // Add border to panel
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Create text area
        JTextArea textArea = new JTextArea();
        // Make text area non editable
        textArea.setEditable(false);
        // Left align text area
        textArea.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Add all customer information to text area
        for (String line : data) textArea.append(line + "\n");

        // Initialize scroll pane
        JScrollPane scrollPane = new JScrollPane(textArea);
        // Left align scroll pane (is needed for box layout)
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Set preferred size on scroll pane
        scrollPane.setPreferredSize(new Dimension(350, 200));
        // Add scroll pane to panel
        panel.add(scrollPane);
        // Add box to panel
        panel.add(Box.createVerticalStrut(10));

        // Initialize buttons for customer actions
        JButton changeNameBtn = new JButton("Change Name");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton transactionsBtn = new JButton("Get Transactions");
        JButton backBtn = new JButton("Back");
        JButton addSavingsBtn = new JButton("Add Savings Account");
        JButton addCreditBtn = new JButton("Add Credit Account");
        JButton deleteCustomerBtn = new JButton("Delete Customer");
        JButton removeAccountBtn = new JButton("Remove Account");

        // attach buttons for staff view
        if (!isPrivate) {
            JButton[] staffButtons = { changeNameBtn, addSavingsBtn, addCreditBtn, depositBtn,
                     withdrawBtn, transactionsBtn, removeAccountBtn, deleteCustomerBtn, backBtn };
            addButtonsWithListeners(staffButtons);
        }
        // attach buttons for private view
        else {
            JButton[] privateButtons = { depositBtn, withdrawBtn, transactionsBtn, backBtn };
            addButtonsWithListeners(privateButtons);
        }

        // Refreshes the layout
        panel.revalidate();
        // Redraw panel//
        panel.repaint();
    }

    /**
     * method to add multiple buttons with attached MenuActions listener
     * @param buttons - array of buttons to add
     */
    private void addButtonsWithListeners(JButton[] buttons) {
    		// Loop through buttons
        for (JButton btn : buttons) {
        		// Left align button
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            // Add action listener
            btn.addActionListener(actions);
            // Add button to panel
            panel.add(btn);
            // Add space under button
            panel.add(Box.createVerticalStrut(5));
        }
    }

    /**
     * Show private mode page
     * Allows user to input SSN to access account.
     */
    public void showPrivateMode() {
    		// Empty panel
        panel.removeAll();
        // Change window title
        setTitle("Bank Menu - Private");
        // Change layout to box layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // Add border to panel
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // label and input field for SSN
        JLabel ssnLabel = new JLabel("Enter your SSN:");
        ssnLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        privateSSNField = new JTextField(15);
        privateSSNField.setMaximumSize(privateSSNField.getPreferredSize());
        privateSSNField.setAlignmentX(Component.LEFT_ALIGNMENT);

        // submit button
        JButton submitBtn = new JButton("Submit");
        submitBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        submitBtn.addActionListener(actions);

        // back button
        JButton backBtn = new JButton("Back");
        backBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        backBtn.addActionListener(actions);

        // add components to panel
        panel.add(ssnLabel);
        panel.add(privateSSNField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(submitBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(backBtn);
        panel.add(Box.createVerticalGlue());

        panel.revalidate();
        panel.repaint();
    }


    /**
     * Get current SSN
     * @return currentSSN - SSN of selected customer
     */
    public String getCurrentSSN() {
        return currentSSN;
    }

    /**
     * Set current SSN
     * @param ssn - SSN of selected customer
     */
    public void setCurrentSSN(String ssn) {
        currentSSN = ssn;
    }

    /**
     * Get BankLogic instance
     * @return bankLogic instance
     */
    public BankLogic getBankLogic() {
        return bankLogic;
    }
}