package haegerconsulting.Calculator;

import haegerconsulting.Calculator.DataBaseConnector;
import haegerconsulting.calculatorengines.Adder;

import java.sql.SQLException;

public class Calculator {

    static Adder adder = new Adder();

    public static void main(String[] args) throws SQLException {
        DataBaseConnector myDataBaseConnector = new DataBaseConnector();
        // myDataBaseConnector.createTable();
        int a = args.length > 0 ? Integer.parseInt(args[0]) : 23; // Default to 23
        int b = args.length > 1 ? Integer.parseInt(args[1]) : 42; // Default to 42
        adder.setFirstVariable(a);
        adder.setSecondVariable(b);
        int result = adder.addAll();
        System.out.println( a + " + " + b + "  = " + result );
        myDataBaseConnector.writeEntryToTable(a, b, result);
        myDataBaseConnector.log_table();
    }
}