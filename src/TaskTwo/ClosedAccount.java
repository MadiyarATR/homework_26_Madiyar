package TaskTwo;

class ClosedAccount extends Account {
    public ClosedAccount(String number, double balance) {
        super(number, balance);
    }
    @Override
    public String getAccountType() {
        return "Closed Account";
    }
}