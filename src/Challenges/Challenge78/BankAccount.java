package Challenges.Challenge78;

public class BankAccount {

        private long accountNumber;
        private String accountHolderName;
        private double balance;


    public BankAccount(String accountHolderName, long accountNumber) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
    }

    public void deposit(double money) {
        if (money <= 0) {
            System.out.println("Invalid deposit :");
        } else {
            this.balance += money;
            System.out.println("Successfully Submitted the money");
        }
    }
        public double withdraw(double money){
            if ( money <= 0){
                System.out.println("Invalid Money : Withdrawal");
            }else if (balance >= money){
                this.balance -= money;
                System.out.println("Successfully withdraw done");
            }else{
                money = balance;
                balance =0;
            }
            return money;
        }



    }


