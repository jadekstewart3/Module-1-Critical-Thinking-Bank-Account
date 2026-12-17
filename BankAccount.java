/**
 * BankAccount is the superclass for all account types.
 * It stores the account holder's name, account ID, and balance,
 * and provides basic deposit and withdrawal operations.
 */
public class BankAccount {
    private String firstName;
    private String lastName;
    private Integer accountID; // Integer instead of int so a blank account can show the ID hasn't been set
    private double balance;

    /**
     * Creates a new account for the given holder. Every new account
     * starts with a balance of zero.
     */
    public BankAccount(String firstName, String lastName, Integer accountID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
        this.balance = 0;
    }

    /**
     * Zero-argument constructor. Creates an empty account with blank names,
     * no account ID (null), and a balance of zero. Details can be filled
     * in later using the setters.
     */
    public BankAccount() {
        this.firstName = "";
        this.lastName = "";
        this.accountID = null;
        this.balance = 0;
    }

    // setters - allow account details to be changed after creation

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setAccountID(Integer accountID) {
        this.accountID = accountID;
    }

    // getters - give read-only access to the private fields

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getAccountID() {
        return accountID;
    }

    // balance has no setter; it only changes through deposit() and withdrawal()
    public double getBalance() {
        return balance;
    }

    /**
     * Adds the given amount to the balance.
     * Returns the updated balance.
     */
    public double deposit(double amount) {
        positiveAmountCheck(amount);
        balance += amount;
        return balance;
    }

    /**
     * Subtracts the given amount from the balance.
     * No overdraft check is done here; subclasses can add their own rules.
     * Returns the updated balance.
     */
    public double withdrawal(double amount) {
        positiveAmountCheck(amount);
        balance -= amount;
        return balance;
    }

    /**
     * Guard clause used before any balance change. Throws an
     * IllegalArgumentException if the amount is zero or negative.
     * Protected so subclasses like CheckingAccount can reuse it.
     */
    protected void positiveAmountCheck(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }

    /**
     * Formats an amount as currency with commas and two decimal places
     * (e.g. 1234.5 -> "$1,234.50"). Negative amounts put the minus sign
     * before the dollar sign (e.g. "-$30.00").
     */
    protected String formatMoney(double amount) {
        if (amount < 0) {
            return String.format("-$%,.2f", Math.abs(amount));
        } else {
            return String.format("$%,.2f", amount);
        }
    }

    // Prints all account information
    public void accountSummary() {
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        if (accountID == null) {
            System.out.println("Account id has not been set.");
        } else {
            System.out.println("Account id: " + accountID);
        }
        System.out.println("Balance: " + formatMoney(balance));
    }
}
