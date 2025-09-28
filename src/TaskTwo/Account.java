package TaskTwo;

abstract class Account {
    protected String number;
    protected double balance;

    public Account(String number, double balance) {
        this.number = number;
        this.balance = balance;
    }
    public abstract String getAccountType();
    public double getBalance() {
        return balance;
    }

    public String getNumber() {
        return number;
    }
}