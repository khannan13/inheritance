package bank;

public class Bank {

    public static void main(String[] args) {

        
        SavingsAccount tabungan = new SavingsAccount("1201", 1000000, 0.05);
        tabungan.addInterest(); // Tambah bunga
        System.out.println("Saldo Tabungan setelah bunga: Rp " + tabungan.getBalance());

        
        CheckingAccount giro = new CheckingAccount("2210", 500000, 200000);
        giro.withdraw(600000); 
        System.out.println("Saldo Giro setelah penarikan: Rp " + giro.getBalance());

    }
}


class Account {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Saldo tidak mencukupi.");
        }
    }

    public double getBalance() {
        return balance;
    }
}


class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        balance += balance * interestRate;
    }
}


class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
        } else {
            System.out.println("Penarikan melebihi batas overdraft.");
        }
    }
}
