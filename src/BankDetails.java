/*
Mona Mmogi Muganzi
BankDetails.java
17/10/2025
program carries out basic banking operations like deposit, withdraw, interest calculation and transfer.
Cohort B
 */
public class BankDetails {
    //to show the types of bank accounts
    public enum AccountType {
        CURRENT, SAVINGS
    }
//creating a class BankAccount and declaring attributes
    static class BankAccount {
        AccountType accType;
        String accID;
        double balance;
        int numWithdrawals;
        boolean inTheRed;
        double minBalance;
        static final double CURRENT_ACCT_MIN_BALANCE = 50;
        static final double SAVINGS_ACCT_MIN_BALANCE = 100;
        double interestRate;
        double maintenanceFee;
        int withdrawalLimit;
        static final double SAVINGS_ACCT_INTEREST_RATE = 0.05;
        static final int SAVINGS_WITHDRAWAL_LIMIT = 2;
        static final double CURRENT_ACCT_MAINTENANCE_FEE = 10;

//constructor 1. creates a new account with no starting balance
        public BankAccount(AccountType type, String id) {
            this.accType = type;
            this.accID = id;
            this.balance = 0;
            this.numWithdrawals = 0;
            //sets values depennding on account type
            if (type == AccountType.CURRENT) {
                this.minBalance = CURRENT_ACCT_MIN_BALANCE;
                this.interestRate = 0;
                this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
                this.withdrawalLimit = -1;
            } else {
                this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
                this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
                this.maintenanceFee = 0;
                this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
            }
            this.inTheRed = this.balance < this.minBalance;

        }
//constructor 2. creates a new account with an opening balance
        public BankAccount(AccountType type, String id, double openingBalance) {
            this.accType = type;
            this.accID = id;
            this.balance = openingBalance;
            this.numWithdrawals = 0;
            //sets values depending on the account type
            if (type == AccountType.CURRENT) {
                this.minBalance = CURRENT_ACCT_MIN_BALANCE;
                this.interestRate = 0;
                this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;

            } else {
                this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
                this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
                this.maintenanceFee = 0;
                this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
            }
            this.inTheRed = this.balance < this.minBalance;
        }
//returns balance
        public double getBalance() {
            return balance;
        }
//returns account type
        public AccountType getAccType() {
            return accType;
        }
//returns account id
        public String getAccID() {
            return accID;
        }
//changes minimum balance
        public void setMinBalance(double minBalance) {
            this.minBalance = minBalance;
        }
//withdraw money from account
        public boolean withdraw(double amount) {
            if (!(balance - amount < minBalance || numWithdrawals >= withdrawalLimit || inTheRed)) {
                balance = getBalance() - amount;
                numWithdrawals++;
                inTheRed = balance < minBalance;
                return true;
            } else {
                if (inTheRed) {
                    System.out.println("Sorry, Account is in the red.");
                    return false;
                }
                if (withdrawalLimit != -1 && numWithdrawals >= withdrawalLimit) {
                    System.out.println("Sorry, withdrawal limit exceeded.");
                    return false;
                }
                if (balance - amount < minBalance) {
                    System.out.println("Sorry, insufficient balance");
                    return false;
                }
                return false;
            }
        }
//deposit money into the account
        public void deposit(double amount) {
            balance += amount;
        }
//monthly maintenance tasks
        public void performMonthlyMaintenance() {
            //Simple Interest=P×r×t
            double t = 1.0 / 12.0;
            double earnedInterest = interestRate * balance * t;
            double fee = maintenanceFee;
            balance = balance + earnedInterest - fee;
            numWithdrawals = 0;
            inTheRed = balance < minBalance;
            System.out.println("Earned Interest: " + earnedInterest);
            System.out.println("Maintenance fee: " + fee);
            System.out.println("Updated balance: " + balance);

            if (inTheRed) {
                System.out.println("WARNING! This account is in the red.");
            }


        }
//transfer money between accounts
        public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {
            if (transferTo) {
                if (this.withdraw(amount)) {
                    otherAccount.deposit(amount);
                    System.out.println(amount + " sent to " + otherAccount.getAccID());
                    return true;
                } else {
                    System.out.println("Transfer failed");
                    return false;
                }
            } else {
                if (otherAccount.withdraw(amount)) {
                    this.deposit(amount);
                    System.out.println(amount + " received from " + otherAccount.getAccID());
                    return true;
                } else {
                    System.out.println("Transfer failed");
                    return false;
                }
            }
        }


    }

}


