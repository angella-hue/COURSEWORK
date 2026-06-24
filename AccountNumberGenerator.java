import java.sql.*;

public class AccountNumberGenerator {
    public static String branchCode(String branch) {
        return switch (branch) {
            case "Kampala" -> "KLA";
            case "Gulu" -> "GUL";
            case "Mbarara" -> "MBR";
            case "Jinja" -> "JNJ";
            case "Mbale" -> "MBL";
            default -> "UNK";
        };
    }

    public static String generate(String branch, int year, Connection conn) throws SQLException {
        String code = branchCode(branch);
        int next = 1;

        String sql = "SELECT COUNT(*) FROM Accounts WHERE AccountNumber LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code + "-" + year + "-%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) next = rs.getInt(1) + 1;
            }
        }
        return String.format("%s-%d-%06d", code, year, next);
    }
}