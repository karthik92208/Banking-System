package Task6;

import java.util.ArrayList;
import java.util.List;

class Account{
    protected long accountNumber;
    protected String accountHolderName;
    protected double accountBalance;
    protected String accountType;
    private List<String> transactions ;

    Account(String name, long acc_no, String type ){
        accountHolderName = name;
        accountNumber = acc_no;
        accountBalance = 0.00;
        accountType = type;
        transactions = new ArrayList<>();
    }

    //This method displays the account details of each user.
    public void getAccountDetails(){
        System.out.println("\n_______________________________________");
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Available Balance: " + accountBalance);
        System.out.println("_______________________________________");

    }

    //This method is used to deposit money into an account.
    public void deposit(double amount){
        if(amount > 0){
            accountBalance += amount;
            System.out.println("\nTransaction Successful. " + amount + " Credited ");
        }
        else{
            System.out.println("\nError! invalid Entry. Please enter a valid amount to deposit. ");
        }
    }

    //This method is used to withdraw money from an account.
    public void withdrawal(double amount){
        if(amount > 0 && amount <= accountBalance){
            accountBalance -= amount;
            System.out.println("\nTransaction Successful. " + amount + " Debited");
        } else if (amount >accountBalance) {
            System.out.println("\nInsufficient funds!");
        } else{
            System.out.println("\nError! Invalid Entry. Please enter a valid amount to withdraw.");
        }
    }

    public void update(String name){
        accountHolderName = name;
        System.out.println("Name updated successfully for account number: " + accountNumber);
    }
    //This method displays current balance.
    public double showBalance(){
        return accountBalance;
    }

    //This method find's the account number.
    public long getAccountNumber(){
        return accountNumber;
    }

    //This method adds the transaction log to the list.
    public void addTransaction(String log){
        transactions.add(log);
    }

    //This method displays the transaction logs.
    public void TransactionHistory(){
        if(transactions.isEmpty()){
            System.out.println("No Transactions ");
        } else {
            for(String s: transactions){
                System.out.println(s);
            }
        }
    }

    //This method return's account type
    public String toString(){
        return "Name: " + accountHolderName + "\nAccount Number: " + accountNumber + "\nAvailable Balance: " + accountBalance;
    }
}
