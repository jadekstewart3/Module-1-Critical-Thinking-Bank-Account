/**
 * CheckingAccount is a subclass of BankAccount.
 * It adds an interest rate and allows overdrafts,
 * charging a flat fee whenever a withdrawal exceeds the balance.
 */
public class CheckingAccount extends BankAccount{
  private double interestRate; // stored as a decimal (0.02 = 2%)
  private final double overdraftFee = 30.00; // flat fee charged on every overdraft

  // Creates a checking account with a specific interest rate.
  // super(...) passes the shared fields up to the BankAccount constructor.
  public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
    super(firstName, lastName, accountID);
    this.interestRate = interestRate;
  }

  // Creates a checking account using the default interest rate.
  // this(...) reuses the constructor above instead of repeating its code.
  public CheckingAccount(String firstName, String lastName, int accountID){
    this(firstName, lastName, accountID, 0.02); //default rate
  }

  /**
   * Withdraws money from the account. If the amount is more than the
   * current balance, the overdraft fee is added to the withdrawal and
   * a message shows the fee and the new (negative) balance.
   * Returns the updated balance.
   */
  public double processWithdrawal(double amount){
    positiveAmountCheck(amount);
    if(amount > getBalance()){
      // overdraft: take out the amount plus the fee in a single withdrawal
      withdrawal(amount + overdraftFee);
      System.out.printf("You have overdrafted your account. Overdraft fee of %s applied! Balance: %s%n",
        formatMoney(overdraftFee), formatMoney(getBalance()));
      return getBalance();
    }else{
      // enough money in the account: normal withdrawal, no fee
      withdrawal(amount);
      System.out.printf("You have a remaining balance of %s%n", formatMoney(getBalance()));
      return getBalance();
    }
  }

  // Prints the inherited account details, then the checking-specific interest rate
  public void displayAccount(){
    super.accountSummary();
    System.out.printf("Interest Rate: %.2f%%%n", (interestRate * 100));
    System.out.println("--------------------------------");
  }

}
