package Task6;

class SavingsAccount extends Account{
    private final double interestRate = 0.06;

    SavingsAccount(String name, long accNo, String type){
        super(name, accNo, type);
    }

    public void addInterest(long accNo){
        double interest = accountBalance * interestRate;
        accountBalance += interest;
        System.out.println("Interest Added. " + interest);
    }

    //Limit set to Rs.100000 for each transaction for savings account.
    @Override
    public void deposit(double amount){
        if(amount > 0 && amount <= 100000){
            accountBalance += amount;
            System.out.println("\nTransaction Successful. " + amount + " credited.");
        } else if (amount > 100000) {
            System.out.println("\nTransaction Declined! Error: Amount Deposit limit exceeded for savings account. \nplease enter amount between (0 - 100000)");
        } else {
            System.out.println("\nError! invalid Entry. Please enter a valid amount to deposit. ");
        }
    }

    //Limit set to Rs.40000 for each transaction for savings account.
    @Override
    public void withdrawal(double amount){
        if(amount > 0 && amount < accountBalance && amount < 40000){
            accountBalance -= amount;
            System.out.println("\nTransaction Successful. " + amount + " debited.");
        } else if (amount > 40000) {
            System.out.println("\nTransaction Declined! Error: Withdrawal amount limit exceeded for savings account.");
        } else if (amount > accountBalance) {
            System.out.println("\nInsufficient funds!");
        } else {
            System.out.println("\nError! invalid Entry. Please enter a valid amount to Withdraw. ");
        }
    }

}

