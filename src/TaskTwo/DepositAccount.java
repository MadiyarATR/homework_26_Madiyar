package TaskTwo;

class DepositAccount extends Account {
    public DepositAccount(String number, double balance) {
        super(number, balance);
    }
    @Override
    public String getAccountType() {
        return "Deposit Account";
    }
}