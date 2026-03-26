class BankAccount {

    private double balance;

    BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    double deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount !!");
        }
        balance += amount;
        return balance;
    }

    double withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount > balance) {
            throw new ArithmeticException("Insufficient balance");
        }
        balance -= amount;
        return balance;
    }

    double getBalance() {
        return balance;
    }
}