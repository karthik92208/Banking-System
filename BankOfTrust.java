package Task6;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

class BankOfTrust{
    private static final long initialAccountNumber =22082003000L;
    private static long counter = initialAccountNumber;
    private String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    private int accountsCount = 0;
    int sNo = 0;

    public ArrayList<Account> accounts = new ArrayList<>();

    //This method generates an 11 digit unique Account number for each user.
    public static long accountNumberGenerator(){
        counter++;
        return counter;
    }

    //This method returns an object/instance of a specific account.
    public Account findAccount(long accNo){
        for(Account acc: accounts){
            if(acc.getAccountNumber() == accNo){
                return acc;
            }
        }
        return null;
    }


    public void createAccount(String name, String type){
        long accountNumber = BankOfTrust.accountNumberGenerator();
        Account newAccount;

        if(type.equalsIgnoreCase("Savings")){
            newAccount = new SavingsAccount(name, accountNumber, type);
        } else if (type.equalsIgnoreCase("Current")) {
            newAccount = new CurrentAccount(name, accountNumber, type);
        } else {
            System.out.println("\nInvalid Account Type!. Defaulting to general account.");
            newAccount = new Account(name, accountNumber, "General");
        }
        accounts.add(newAccount);
        accountsCount ++;
        System.out.println("\nAccount Created Successfully. Your Account number is " + accountNumber );
    }

    public void depositToAccount(long accNo, int amount){
        Account acc = findAccount(accNo);
        if(acc != null){
            acc.deposit(amount);
            double balance = acc.showBalance();
            sNo++;
            acc.addTransaction(sNo+". Rs."+amount+" Credited  on " + time + "| Available balance: " + balance);
        } else {
            System.out.println("\nAccount not found!");
        }
    }

    public void withdrawFromAccount(long accNo, int amount){
        Account acc = findAccount(accNo);
        if(acc != null){
            acc.withdrawal(amount);
            double balance = acc.showBalance();
            sNo++;
            acc.addTransaction(sNo+". Rs."+amount+" Debited  on " + time + "| Available balance: " + balance);
        } else {
            System.out.println("\nAccount not found!");
        }
    }

    public void updateAccount(long accNo, String name){
        Account acc = findAccount(accNo);
        if(acc != null){
            acc.update(name);
        } else {
            System.out.println("Account not found!");
        }
    }
    public void getBalance(long accNo){
        Account acc1 = findAccount(accNo);
        if(acc1 != null){
            for(Account acc: accounts){
                if(acc.getAccountNumber() == accNo){
                    System.out.println("\nAvailable Balance: " + acc.showBalance());
                }
            }
        } else {
            System.out.println("\nInvalid Account Number!");
        }

    }

    public void showTransaction(long accNo){
        Account obj = findAccount(accNo);
        if(obj != null) {
            obj.getAccountDetails();
            System.out.println("\n Recent Transactions :");
            for (Account acc : accounts) {
                if (acc.getAccountNumber() == accNo) {
                    acc.TransactionHistory();
                }
            }
        } else {
            System.out.println("\nError: Invalid Account Number!");
        }

    }

    public void showAccountDetails(long accNo){
        Account acc = findAccount(accNo);
        if (acc != null){
            acc.getAccountDetails();
        } else {
            System.out.println("Error: Account not found!");
        }
    }

    public void showAllAccounts(){
        System.out.println("\n_______________________________________");
        System.out.print("Accounts Available:  " + accountsCount);
        if(accounts.isEmpty()){
            System.out.println("\n_______________________________________");
        } else {
            for (Account acc : accounts) {
                acc.getAccountDetails();
            }
        }
    }

    public void deleteAccount(long acc_no){
        Account acc = findAccount(acc_no);
        accounts.remove(acc);
        System.out.println("\nAccount deleted successfully");
    }

}

