public abstract class Account {
    protected String firstName;
    protected String lastName;
    protected String nin;
    protected String email;
    protected String phone;
    protected String dob;
    protected String accountType;
    protected String branch;
    protected double deposit;

    public Account(String firstName, String lastName, String nin, String email,
                   String phone, String dob, String accountType, String branch, double deposit) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.nin = nin;
        this.email = email;
        this.phone = phone;
        this.dob = dob;
        this.accountType = accountType;
        this.branch = branch;
        this.deposit = deposit;
    }

    public abstract double minimumDeposit();

    public String getFullName() {
        return firstName + " " + lastName;
    }
}