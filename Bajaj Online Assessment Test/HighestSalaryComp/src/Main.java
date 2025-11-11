import java.sql.*;

public class Main {
    public static void main(String[] args) {
        // Read DB connection settings from environment variables when available.
        // Environment variables supported: DB_URL, DB_USER, DB_PASSWORD
        String url = System.getenv("DB_URL");
        if (url == null || url.isEmpty()) url = "jdbc:mysql://localhost:3306/company";

        String user = System.getenv("DB_USER");
        if (user == null || user.isEmpty()) user = "root";

        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isEmpty()) password = "your_password";

        String query = """
            SELECT 
                p.AMOUNT AS SALARY,
                CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,
                TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,
                d.DEPARTMENT_NAME
            FROM PAYMENTS p
            JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID
            JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
            WHERE DAY(p.PAYMENT_TIME) != 1
            ORDER BY p.AMOUNT DESC
            LIMIT 1;
        """;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                System.out.println("SALARY: " + rs.getDouble("SALARY"));
                System.out.println("NAME: " + rs.getString("NAME"));
                System.out.println("AGE: " + rs.getInt("AGE"));
                System.out.println("DEPARTMENT: " + rs.getString("DEPARTMENT_NAME"));
            } else {
                System.out.println("No results found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
