import java.util.*;

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option1 = 0;
        int option2;

        do {
            System.out.println("""
                    please choose:
                    1> create a new account
                    2> existing account
                    3> close the program
                    """);
            option1 = sc.nextInt();
            sc.nextLine();
            if (option1 == 1) {
                if (BankAccount.index >= 10) {
                    System.out.print("Account limit reached. Cannot create more accounts:");
                    continue;
                }

                BankAccount newAccount = new BankAccount();
                System.out.println("Enter the Holder name:");
                newAccount.holderName = sc.nextLine();

                System.out.print("Enter Email: ");
                newAccount.email = sc.nextLine();

                System.out.print("Enter Phone: ");
                newAccount.phone = sc.nextLine();

                System.out.print("Enter Branch Name: ");
                newAccount.branchName = sc.nextLine();

                System.out.print("Enter IFSC Code: ");
                newAccount.ifscCode = sc.nextLine();

                System.out.print("Enter Bank Name: ");
                newAccount.bankName = sc.nextLine();

                newAccount.accountNumber = newAccount.generateAccountNumber(newAccount.holderName);
                newAccount.balance = 0.0;

                BankAccount.bankAccounts[BankAccount.index++] = newAccount;
                System.out.println("Account created successfully.");
                System.out.println("Your Account Number is: " + newAccount.accountNumber);

            } else if (option1 == 2) {
                System.out.println("enter your account Number:");
                String accNum = sc.nextLine();
                BankAccount acc = BankAccount.getAccountByNumber(accNum);

                if (acc == null) {
                    System.out.println("Invalid Account Number, please try again");
                    continue;
                }
                do {
                    System.out.println("""
                            please choose:
                            1> credit balance
                            2> debit balance
                            3> view account balance
                            4> view account details
                            5> go to previous menu
                            6> close the program
                            
                            """);
                    option2 = sc.nextInt();

                    if (option2 == 1) {
                        System.out.println("Enter amount to credit:");
                        double amount = sc.nextDouble();
                        acc.creditBalance(amount);
                    } else if (option2 == 2) {
                        System.out.println("Enter amount to debit:");
                        double amount = sc.nextDouble();
                        acc.debitBalance(amount);
                    } else if (option2 == 3) {
                        acc.viewBalance();
                    } else if (option2 == 4) {
                        acc.viewDetails();  // Fixed method name
                    } else if (option2 == 5) {
                        break;
                    } else if (option2 == 6) {
                        System.out.println("closing the program");
                        System.exit(0);
                    } else {
                        System.out.println("Invalid option! please try again.");
                    }

                } while (option2 != 6);

            } else if (option1 == 3) {
                System.out.println("program closed. Thank you!");
                break;
            } else {
                System.out.println("invalid option! please choose again.");
            }
        } while (option1 != 3);
        sc.close();
    }
}

class BankAccount {
    String holderName;
    String email;
    String phone;
    String accountNumber;
    String ifscCode;
    String branchName;
    String bankName;
    Double balance;

    static BankAccount[] bankAccounts = new BankAccount[10];
    static int index = 0;

    public String generateAccountNumber(String name) {
        Random rand = new Random();
        String accNum;
        do {
            int randomNum = 1000 + rand.nextInt(9000);
            accNum = name.substring(0, Math.min(3, name.length())).toUpperCase() + randomNum;
        } while (!validateAccountNumberByUnique(accNum));
        return accNum;
    }

    public boolean validateAccountNumberByUnique(String accountNumber) {
        for (int i = 0; i < index; i++) {
            if (bankAccounts[i].accountNumber.equals(accountNumber)) {
                return false;
            }
        }
        return true;
    }

    public static BankAccount getAccountByNumber(String accountNumber) {
        for (int i = 0; i < index; i++) {
            if (bankAccounts[i].accountNumber.equals(accountNumber)) {
                return bankAccounts[i];
            }
        }
        return null;
    }

    public void creditBalance(double amount) {
        this.balance += amount;
        System.out.println("Balance credited successfully!");
        System.out.println("Final amount is: " + this.balance);
    }

    public void debitBalance(double amount) {
        if (amount > this.balance) {
            System.out.println("Insufficient fund, please enter a valid balance.");
        } else {
            this.balance -= amount;
            System.out.println("Balance debited successfully!");
            System.out.println("Final amount is: " + this.balance);
        }
    }

    public void viewBalance() {
        System.out.println("Final amount is: " + this.balance);
    }

    public void viewDetails() {
        System.out.println("Account details");
        System.out.println("Holder name: " + holderName);
        System.out.println("Account number: " + accountNumber);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Branch name: " + branchName);
        System.out.println("IFSC code: " + ifscCode);
        System.out.println("Bank name: " + bankName);
        System.out.println("Balance: " + balance);
    }
}