package TaskTwo;

class TransitAccount extends Account {
    public TransitAccount(String number, double balance) {
        super(number, balance);
    }
    @Override
    public String getAccountType() {
        return "Transit Account";
    }
}