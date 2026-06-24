import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AccountFormApp extends Application {

    private TextField firstNameField = new TextField();
    private TextField lastNameField = new TextField();
    private TextField ninField = new TextField();
    private TextField emailField = new TextField();
    private TextField confirmEmailField = new TextField();
    private TextField phoneField = new TextField();
    private PasswordField pinField = new PasswordField();
    private PasswordField confirmPinField = new PasswordField();
    private TextField depositField = new TextField();
    private TextField secondNinField = new TextField();

    private ComboBox<Integer> yearBox = new ComboBox<>();
    private ComboBox<String> monthBox = new ComboBox<>();
    private ComboBox<Integer> dayBox = new ComboBox<>();
    private ComboBox<String> accountTypeBox = new ComboBox<>();
    private ComboBox<String> branchBox = new ComboBox<>();

    private Label firstNameError = new Label();
    private Label lastNameError = new Label();
    private Label ninError = new Label();
    private Label emailError = new Label();
    private Label confirmEmailError = new Label();
    private Label phoneError = new Label();
    private Label pinError = new Label();
    private Label confirmPinError = new Label();
    private Label dobError = new Label();
    private Label accountTypeError = new Label();
    private Label branchError = new Label();
    private Label depositError = new Label();
    private Label secondNinError = new Label();

    private TextArea summaryArea = new TextArea();

    @Override
    public void start(Stage stage) {
        configureErrors();

        yearBox.getItems().addAll(constructYears());
        monthBox.getItems().addAll("January","February","March","April","May","June","July","August","September","October","November","December");
        accountTypeBox.getItems().addAll("Savings","Current","Fixed Deposit","Student","Joint");
        branchBox.getItems().addAll("Kampala","Gulu","Mbarara","Jinja","Mbale");

        yearBox.setPromptText("Year");
        monthBox.setPromptText("Month");
        dayBox.setPromptText("Day");
        accountTypeBox.setPromptText("Account Type");
        branchBox.setPromptText("Branch");

        yearBox.setOnAction(e -> updateDays());
        monthBox.setOnAction(e -> updateDays());

        summaryArea.setEditable(false);
        summaryArea.setPrefRowCount(6);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.setPadding(new Insets(15));

        int r = 0;
        addRow(grid, r++, "First Name", firstNameField, firstNameError);
        addRow(grid, r++, "Last Name", lastNameField, lastNameError);
        addRow(grid, r++, "NIN", ninField, ninError);
        addRow(grid, r++, "Email", emailField, emailError);
        addRow(grid, r++, "Confirm Email", confirmEmailField, confirmEmailError);
        addRow(grid, r++, "Phone Number", phoneField, phoneError);
        addRow(grid, r++, "PIN", pinField, pinError);
        addRow(grid, r++, "Confirm PIN", confirmPinField, confirmPinError);

        HBox dobBox = new HBox(8, yearBox, monthBox, dayBox);
        grid.add(new Label("Date of Birth"), 0, r);
        grid.add(dobBox, 1, r);
        grid.add(dobError, 2, r++);

        grid.add(new Label("Account Type"), 0, r);
        grid.add(accountTypeBox, 1, r);
        grid.add(accountTypeError, 2, r++);

        grid.add(new Label("Branch"), 0, r);
        grid.add(branchBox, 1, r);
        grid.add(branchError, 2, r++);

        addRow(grid, r++, "Opening Deposit", depositField, depositError);
        addRow(grid, r++, "Second NIN (Joint only)", secondNinField, secondNinError);

        Button submit = new Button("Submit");
        Button reset = new Button("Reset");
        submit.setOnAction(e -> handleSubmit());
        reset.setOnAction(e -> resetForm());

        HBox buttons = new HBox(10, submit, reset);

        VBox root = new VBox(12,
                grid,
                buttons,
                new Label("Account Summary is Below:"),
                summaryArea
        );
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 1050, 750));
        stage.setTitle("First Bank Uganda - New Account Opening");
        stage.show();
    }

    private void addRow(GridPane grid, int row, String label, Control field, Label error) {
        grid.add(new Label(label), 0, row);
        grid.add(field, 1, row);
        grid.add(error, 2, row);
    }

    private void configureErrors() {
        for (Label l : new Label[]{firstNameError,lastNameError,ninError,emailError,confirmEmailError,phoneError,pinError,confirmPinError,dobError,accountTypeError,branchError,depositError,secondNinError}) {
            l.setStyle("-fx-text-fill: red;");
        }
    }

    private void updateDays() {
        if (yearBox.getValue() == null || monthBox.getValue() == null) return;
        int year = yearBox.getValue();
        int month = monthBox.getSelectionModel().getSelectedIndex() + 1;
        int days = Validator.daysInMonth(year, month);
        dayBox.getItems().setAll();
        for (int i = 1; i <= days; i++) dayBox.getItems().add(i);
    }

    private List<Integer> constructYears() {
        List<Integer> years = new ArrayList<>();
        int current = LocalDate.now().getYear();
        for (int y = current - 75; y <= current - 18; y++) years.add(y);
        return years;
    }

    private void clearErrors() {
        firstNameError.setText("");
        lastNameError.setText("");
        ninError.setText("");
        emailError.setText("");
        confirmEmailError.setText("");
        phoneError.setText("");
        pinError.setText("");
        confirmPinError.setText("");
        dobError.setText("");
        accountTypeError.setText("");
        branchError.setText("");
        depositError.setText("");
        secondNinError.setText("");
    }

    private void resetForm() {
        firstNameField.clear();
        lastNameField.clear();
        ninField.clear();
        emailField.clear();
        confirmEmailField.clear();
        phoneField.clear();
        pinField.clear();
        confirmPinField.clear();
        depositField.clear();
        secondNinField.clear();
        yearBox.setValue(null);
        monthBox.setValue(null);
        dayBox.getItems().clear();
        dayBox.setValue(null);
        accountTypeBox.setValue(null);
        branchBox.setValue(null);
        summaryArea.clear();
        clearErrors();
    }

    private void handleSubmit() {
        clearErrors();
        List<String> problems = new ArrayList<>();

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String nin = ninField.getText().trim().toUpperCase();
        String email = emailField.getText().trim();
        String confirmEmail = confirmEmailField.getText().trim();
        String phone = phoneField.getText().trim();
        String pin = pinField.getText().trim();
        String confirmPin = confirmPinField.getText().trim();
        String accountType = accountTypeBox.getValue();
        String branch = branchBox.getValue();
        String secondNin = secondNinField.getText().trim();
        String depositText = depositField.getText().trim();

        if (!Validator.validName(firstName)) { firstNameError.setText("Invalid first name"); problems.add("First name is invalid"); }
        if (!Validator.validName(lastName)) { lastNameError.setText("Invalid last name"); problems.add("Last name is invalid"); }
        if (!Validator.validNIN(nin)) { ninError.setText("Must be 14 uppercase alphanumeric"); problems.add("NIN is invalid"); }
        if (!Validator.validEmail(email)) { emailError.setText("Invalid email"); problems.add("Email is invalid"); }
        if (!Validator.match(email, confirmEmail)) { confirmEmailError.setText("Emails do not match"); problems.add("Email confirmation does not match"); }
        if (!Validator.validPhone(phone)) { phoneError.setText("Must be +256XXXXXXXXX"); problems.add("Phone number is invalid"); }
        if (!Validator.validPin(pin)) { pinError.setText("4-6 digits, not identical"); problems.add("PIN is invalid"); }
        if (!Validator.match(pin, confirmPin)) { confirmPinError.setText("PINs do not match"); problems.add("PIN confirmation does not match"); }
        if (yearBox.getValue() == null || monthBox.getValue() == null || dayBox.getValue() == null) {
            dobError.setText("DOB required");
            problems.add("Date of birth is required");
        }

        if (accountType == null) { accountTypeError.setText("Select account type"); problems.add("Account type is required"); }
        if (branch == null) { branchError.setText("Select branch"); problems.add("Branch is required"); }

        double deposit = 0;
        try {
            deposit = Double.parseDouble(depositText.replace(",", ""));
        } catch (Exception ex) {
            depositError.setText("Enter numeric deposit");
            problems.add("Deposit must be numeric");
        }

        int age = -1;
        if (yearBox.getValue() != null && monthBox.getValue() != null && dayBox.getValue() != null) {
            int year = yearBox.getValue();
            int month = monthBox.getSelectionModel().getSelectedIndex() + 1;
            int day = dayBox.getValue();
            try {
                age = Validator.calculateAge(year, month, day);
                if (!Validator.validAge(age)) {
                    dobError.setText("Age must be 18-75");
                    problems.add("Age must be between 18 and 75");
                }
            } catch (Exception ex) {
                dobError.setText("Invalid DOB");
                problems.add("Date of birth is invalid");
            }
        }

        Account account = null;
        if (accountType != null) {
            account = switch (accountType) {
                case "Savings" -> new SavingsAccount(firstName, lastName, nin, email, phone, getDobString(), accountType, branch, deposit);
                case "Current" -> new CurrentAccount(firstName, lastName, nin, email, phone, getDobString(), accountType, branch, deposit);
                case "Fixed Deposit" -> new FixedDepositAccount(firstName, lastName, nin, email, phone, getDobString(), accountType, branch, deposit);
                case "Student" -> new StudentAccount(firstName, lastName, nin, email, phone, getDobString(), accountType, branch, deposit);
                case "Joint" -> new JointAccount(firstName, lastName, nin, email, phone, getDobString(), accountType, branch, deposit);
                default -> null;
            };
        }

        if (account != null) {
            if (!Validator.validDeposit(deposit, account.minimumDeposit())) {
                depositError.setText("Minimum is " + (long) account.minimumDeposit());
                problems.add("Deposit is below the minimum required");
            }
            if ("Student".equals(accountType) && age != -1 && !Validator.validStudentAge(age)) {
                dobError.setText("Student age must be 18-25");
                problems.add("Student account requires age 18-25");
            }
            if ("Joint".equals(accountType) && Validator.isBlank(secondNin)) {
                secondNinError.setText("Second NIN required");
                problems.add("Joint account requires a second NIN");
            }
        }

        if (!problems.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Validation Errors");
            alert.setHeaderText("Please fix the following problems");
            alert.setContentText(String.join("\n", problems));
            alert.showAndWait();
            return;
        }

        String dob = getDobString();
        String accountNo = "ACC-UNSET";
        try (Connection conn = DatabaseHelper.connect()) {
            accountNo = AccountNumberGenerator.generate(branch, LocalDate.now().getYear(), conn);
        } catch (Exception ex) {
            accountNo = "ERR-000000";
        }

        String summary = String.format(
                "ACC: %s | %s %s | %s | %s | DOB %s | %s | Deposit %, .0f | %s",
                accountNo, firstName, lastName, accountType, branch, dob, phone, deposit, email
        );
        summaryArea.setText(summary);

        try {
            DatabaseHelper.insertAccount(accountNo, firstName, lastName, nin, email, phone, dob, accountType, branch, deposit);
        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText("Record was validated but could not be saved.");
            alert.setContentText(ex.getMessage());
            alert.showAndWait();
        }
    }

    private String getDobString() {
        if (yearBox.getValue() == null || monthBox.getValue() == null || dayBox.getValue() == null) return "";
        int month = monthBox.getSelectionModel().getSelectedIndex() + 1;
        return String.format("%04d-%02d-%02d", yearBox.getValue(), month, dayBox.getValue());
    }

    public static void main(String[] args) {
        launch(args);
    }
}