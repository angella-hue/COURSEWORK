public class FixedDepositAccount extends Account {
    public FixedDepositAccount(String firstName, String lastName, String nin, String email,
                               String phone, String dob, String accountType, String branch, double deposit) {
        super(firstName, lastName, nin, email, phone, dob, accountType, branch, deposit);
    }
    @Override public double minimumDeposit() { return 1000000; }
}