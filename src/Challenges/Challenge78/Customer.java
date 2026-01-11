package Challenges.Challenge78;

public class Customer {
    static void main() {


    BankAccount acc = new BankAccount("Ashish Kumar", 123);

    acc.deposit(200);
        System.out.println(acc.withdraw(300));
        acc.deposit(-70);
        acc.withdraw(0);


    }
}
