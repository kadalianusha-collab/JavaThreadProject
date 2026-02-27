package java8.txt;

interface BankService {

    void withdraw();

    // Default method (Backward compatible)
    default void checkBalance() {
        System.out.println("Checking balance...");
    }

    // Static method
    static void bankInfo() {
        System.out.println("Welcome to ABC Bank");
    }
}

class Customer implements BankService {

    public void withdraw() {
        System.out.println("Money withdrawn");
    }
}

public class DefaultStatic {

    public static void main(String[] args) {

        Customer c = new Customer();

        c.withdraw();       // Abstract method
        c.checkBalance();   // Default method

        BankService.bankInfo();  // Static method
    }
}