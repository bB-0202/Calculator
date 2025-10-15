package haegerconsulting.Calculator;

import java.sql.*;

public class DataBaseConnector {

    private final Connection myFancyDatabaseConnection = DriverManager.getConnection("jdbc:h2:~/test", "sa", "");
    ;

    public DataBaseConnector() throws SQLException {
    }

    public void createTable() throws SQLException {
        Statement statement = myFancyDatabaseConnection.createStatement();
        String sql = """
                 CREATE TABLE calculations (
                 ID INT AUTO_INCREMENT PRIMARY KEY,
                 var1 INT,
                 var2 INT,
                 result INT)
                """;

        statement.execute(sql);
        System.out.println("Table 'calculations' created successfully.");
    }

    public void writeEntryToTable(int var1, int var2, int result) throws SQLException {
        Statement statement = myFancyDatabaseConnection.createStatement();
        String sql_format = """
                INSERT INTO calculations (var1, var2, result)
                VALUES (%d, %d, %d);
                """;
        String sql = sql_format.formatted(var1, var2, result);
        statement.execute(sql);
        System.out.println("Added " + var1 + ", " + var2 + " and " + result + " to table 'calculations'.");
    }

    public void log_table() throws SQLException {
        Statement statement = myFancyDatabaseConnection.createStatement();
        String query = "SELECT * FROM calculations";
        ResultSet rs = statement.executeQuery(query);
        while (rs.next()) {
            // Assume the table has columns id (int) and name (String) for demonstration
            int id = rs.getInt("id");
            int var1 = rs.getInt("var1");
            int var2 = rs.getInt("var2");
            int result = rs.getInt("result");

            // 5. Print each entry
            System.out.println("ID: " + id + ", var1: " + var1 + " + var2: " + var2 + " = " + result);
        }

        String query2 = "SELECT MAX(result) AS maxResult FROM calculations";
        Statement statement2 = myFancyDatabaseConnection.createStatement();
        ResultSet statistics = statement2.executeQuery(query2);

        if (statistics.next()) {
            int maxValue = statistics.getInt("maxResult");
            System.out.println("Maximum historical result: " + maxValue);
        }

    }
}
