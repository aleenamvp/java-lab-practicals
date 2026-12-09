// User-defined exception
class LowBalanceException extends Exception {
    LowBalanceException(String msg) {
        super(msg);
    }
}

class Account {
    double balance = 5000;

    void withdraw(double amt) throws LowBalanceException {
        if (amt > balance)
            throw new LowBalanceException("Not enough balance");

        balance -= amt;
        System.out.println("Withdrawn. Balance: " + balance);
    }
}

public class Practical7 {
    public static void main(String[] args) {
        Account acc = new Account();

        try {
            acc.withdraw(2000);
            acc.withdraw(4000); // This will fail
        } catch (LowBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Done (finally always runs)");
        }
    }
}