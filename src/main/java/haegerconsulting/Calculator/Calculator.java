package haegerconsulting.Calculator;

import haegerconsulting.calculatorengines.Adder;
import java.sql.SQLException;

public class Calculator {

    public static void main(String[] args) throws SQLException {
        Adder adder = new Adder();
        DataBaseConnector myDataBaseConnector = new DataBaseConnector();
        myDataBaseConnector.createTableIfNotExists();
        int a = args.length > 0 ? Integer.parseInt(args[0]) : 23; // Default to 23
        int b = args.length > 1 ? Integer.parseInt(args[1]) : 42; // Default to 42
        adder.setFirstVariable(a);
        adder.setSecondVariable(b);
        int result = adder.addAll();
        System.out.println( a + " + " + b + "  = " + result );
        myDataBaseConnector.writeEntryToTable(a, b, result);
        myDataBaseConnector.logTable();
    }
}