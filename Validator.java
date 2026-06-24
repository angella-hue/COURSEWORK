import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class Validator {
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean validName(String s) {
        return s != null && s.trim().matches("[A-Za-z]{2,30}");
    }

    public static boolean validNIN(String s) {
        return s != null && s.trim().matches("[A-Z0-9]{14}");
    }

    public static boolean validEmail(String s) {
        return s != null && s.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean validPhone(String s) {
        return s != null && s.trim().matches("^\\+256\\d{9}$");
    }

    public static boolean validPin(String s) {
        if (s == null || !s.trim().matches("\\d{4,6}")) return false;
        return !s.matches("(\\d)\\1+");
    }

    public static boolean match(String a, String b) {
        return a != null && b != null && a.trim().equals(b.trim());
    }

    public static int calculateAge(int year, int month, int day) {
        LocalDate dob = LocalDate.of(year, month, day);
        return Period.between(dob, LocalDate.now()).getYears();
    }

    public static boolean validAge(int age) {
        return age >= 18 && age <= 75;
    }

    public static boolean validStudentAge(int age) {
        return age >= 18 && age <= 25;
    }

    public static boolean validDeposit(double deposit, double minimum) {
        return deposit >= minimum;
    }

    public static boolean leapYear(int year) {
        return java.time.Year.isLeap(year);
    }

    public static int daysInMonth(int year, int month) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> leapYear(year) ? 29 : 28;
            default -> 31;
        };
    }
}