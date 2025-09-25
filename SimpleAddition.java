import com.haegerconsulting.calculatorengines.Adder;

public class SimpleAddition {

    public static void main(String[] args) {
        int a = 23;
        int b =42;
        int c = Adder.addTwoNumbers(a, b);
        System.out.println( a + " + " + b + " = " + c);
    }
}