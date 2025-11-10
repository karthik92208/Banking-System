package Task6;

import java.util.*;

public class BankingApp {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        BankOfTrust bot = new BankOfTrust();
        while (true) {
            try {

                String name;
                long acc_no;
                int amount;
                String accType ;

                System.out.println("\n************************ BANK OF TRUST ************************");
                System.out.println("1. User login\n2. Employee Login(password = 22082003)\n3. Exit");
                System.out.print("\nselect an option: ");
                int selection = sc.nextInt();

                if (selection == 1) {
                    boolean userMenu = true;
                        System.out.println("\nWelcome to Bank OF Trust banking services.");
                        while (userMenu) {
                            try {
                                System.out.println("\nUser Menu:\n1. Create new Account");
                                System.out.println("2. Deposit to account");
                                System.out.println("3. Withdraw from account");
                                System.out.println("4. Check Balance");
                                System.out.println("5. Show transaction history");
                                System.out.println("6. Exit");

                                System.out.print("\nSelect an option: ");
                                int choice = sc.nextInt();
                                sc.nextLine();
                                switch (choice) {
                                    case 1:
                                        System.out.print("\nEnter Account Holder Name: ");
                                        name = sc.nextLine();
                                        while (true) {
                                            try {
                                                System.out.print("Select Account Type 1.Savings 2.Current: ");
                                                int input = sc.nextInt();
                                                if (input == 1) {
                                                    accType = "SAVINGS";
                                                    break;
                                                } else if (input == 2) {
                                                    accType = "CURRENT";
                                                    break;
                                                } else {
                                                    System.out.println("Please select a valid option.");
                                                }
                                            } catch (InputMismatchException e) {
                                                System.out.println("Invalid Input! please select an option ");
                                                sc.nextLine();
                                            }
                                        }
                                        bot.createAccount(name, accType);
                                        break;
                                    case 2:
                                        if (bot.accounts.isEmpty()) {
                                            System.out.println("No Accounts Found! Amount deposit cannot be done");
                                            break;
                                        }
                                        while (true) {
                                            try {
                                                System.out.print("\nEnter Account Number: ");
                                                acc_no = sc.nextLong();
                                                while (true) {
                                                    try {
                                                        System.out.print("Enter Amount to deposit: ");
                                                        amount = sc.nextInt();
                                                        bot.depositToAccount(acc_no, amount);
                                                        break;
                                                    } catch (InputMismatchException e) {
                                                        System.out.println("Invalid Input! please enter a valid amount to deposit");
                                                        sc.nextLine();
                                                    }
                                                }
                                                break;
                                            } catch (InputMismatchException e) {
                                                System.out.println("Invalid Input! please enter a valid account number");
                                                sc.nextLine();
                                            }
                                        }
                                        break;
                                    case 3:
                                        if (bot.accounts.isEmpty()) {
                                            System.out.println("No Accounts Found! Amount withdrawal cannot be done");
                                            break;
                                        }
                                        while (true) {
                                            try {
                                                System.out.print("\nEnter Account Number: ");
                                                acc_no = sc.nextLong();
                                                while (true) {
                                                    try {
                                                        System.out.print("Enter Amount to Withdraw: ");
                                                        amount = sc.nextInt();
                                                        bot.withdrawFromAccount(acc_no, amount);
                                                        break;
                                                    } catch (InputMismatchException e) {
                                                        System.out.println("Invalid Input! please enter a valid amount to withdraw");
                                                        sc.nextLine();
                                                    }
                                                }
                                                break;
                                            } catch (InputMismatchException e) {
                                                System.out.println("Invalid Input! please enter a valid account number");
                                                sc.nextLine();
                                            }
                                        }
                                        break;
                                    case 4:
                                        while (true) {
                                            try {
                                                System.out.print("\nEnter Account Number: ");
                                                acc_no = sc.nextLong();
                                                bot.getBalance(acc_no);
                                                break;
                                            } catch (InputMismatchException e) {
                                                System.out.println("Invalid Input! please enter a valid account number");
                                                sc.nextLine();
                                            }
                                        }
                                        break;
                                    case 5:
                                        while (true) {
                                            try {
                                                System.out.print("\nEnter Account Number: ");
                                                acc_no = sc.nextLong();
                                                bot.showTransaction(acc_no);
                                                break;
                                            } catch (InputMismatchException e) {
                                                System.out.println("Invalid Input! please enter a valid account number");
                                                sc.nextLine();
                                            }
                                        }
                                        break;
                                    case 6:
                                        System.out.println("Returning to Main Menu.");
                                        userMenu = false;
                                        break;
                                    default:
                                        System.out.println("Please enter a valid option.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Error: Invalid Input! Please enter a valid option.");
                                sc.nextLine();
                            }
                        }
                } else if (selection == 2) {
                    boolean empMenu = true;
                    while (empMenu) {
                        try {
                            System.out.print("Enter Employee login password: ");
                            int password = sc.nextInt();
                            if (password == 22082003) {

                                while (empMenu) {
                                    try {
                                        System.out.println("\nEmployee Menu:\n1. Create new Account");
                                        System.out.println("2. Update existing Account");
                                        System.out.println("3. Show account details");
                                        System.out.println("4. Show all accounts");
                                        System.out.println("5. Delete Account");//Feature Under Development
                                        System.out.println("6. Exit");

                                        System.out.print("\nSelect an option: ");
                                        int option = sc.nextInt();
                                        sc.nextLine();

                                        switch (option) {
                                            case 1:
                                                System.out.print("\nEnter Account Holder Name: ");
                                                name = sc.nextLine();
                                                while (true) {
                                                    try {
                                                        System.out.print("Select Account Type 1.Savings 2.Current: ");
                                                        int input = sc.nextInt();
                                                        if (input == 1) {
                                                            accType = "SAVINGS";
                                                            break;
                                                        } else if (input == 2) {
                                                            accType = "CURRENT";
                                                            break;
                                                        } else {
                                                            System.out.println("Please select a valid option.");
                                                        }
                                                    } catch (InputMismatchException e){
                                                        System.out.println("Invalid Input! please select an option ");
                                                        sc.nextLine();
                                                    }
                                                }
                                                bot.createAccount(name, accType);
                                                break;
                                            case 2:
                                                while (true) {
                                                    try {
                                                        System.out.print("\nEnter Account Number: ");
                                                        acc_no = sc.nextLong();
                                                        sc.nextLine();
                                                        System.out.print("Enter new name: ");
                                                        String newName = sc.nextLine();

                                                        bot.updateAccount(acc_no, newName);
                                                        break;
                                                    } catch (InputMismatchException e){
                                                        System.out.println("Invalid Input! please enter a valid account number.");
                                                        sc.nextLine();
                                                    }
                                                }
                                            case 3:
                                                while(true) {
                                                    try {
                                                        System.out.print("\nEnter Account Number: ");
                                                        acc_no = sc.nextLong();
                                                        sc.nextLine();
                                                        bot.showAccountDetails(acc_no);
                                                        break;
                                                    } catch (InputMismatchException e){
                                                        System.out.println("Invalid Input! please enter a valid account number");
                                                        sc.nextLine();
                                                    }
                                                }
                                                break;
                                            case 4:
                                                bot.showAllAccounts();
                                                break;
                                            case 5:
                                                while (true) {
                                                    try {
                                                        System.out.print("\nEnter Account Number: ");
                                                        acc_no = sc.nextLong();
                                                        bot.deleteAccount(acc_no);
                                                        break;
                                                    } catch (InputMismatchException e){
                                                        System.out.println("Invalid Input! please enter a valid account number");
                                                        sc.nextLine();
                                                    }
                                                }
                                                break;
                                            case 6:
                                                System.out.println("Returning to Main Menu.");
                                                empMenu = false;
                                                break;
                                            default:
                                                System.out.println("Please enter a valid option.");
                                        }
                                    }
                                    catch (InputMismatchException e){
                                        System.out.println("Invalid Input! please select an option from the menu");
                                        sc.nextLine();
                                    }
                                }
                            } else {
                                System.out.println("\nLogin Failed! Invalid Password");
                            }
                        }
                        catch (InputMismatchException e){
                            System.out.println("Invalid entry! please enter 8 digit numeric password");
                            sc.nextLine();
                        }
                    }
                } else if (selection == 3) {
                    System.out.println("Bank Of Trust Exited.");
                    return;
                } else {
                    System.out.println("\nInvalid choice");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: INVALID INPUT!");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
