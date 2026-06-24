public class JointAccount extends Account {
    public JointAccount(String firstName, String lastName, String nin, String email,
                        String phone, String dob, String accountType, String branch, double deposit) {
        super(firstName, lastName, nin, email, phone, dob, accountType, branch, deposit);
    }
    @Override public double minimumDeposit() { return 100000; }
}