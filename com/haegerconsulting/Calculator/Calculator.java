package com.haegerconsulting.Calculator;

import com.haegerconsulting.calculatorengines.Adder;

public class Calculator {

    static Adder adder = new Adder();

    public static void main(String[] args) {
        int a = args.length > 0 ? Integer.parseInt(args[0]) : 23; // Default to 23
        int b = args.length > 1 ? Integer.parseInt(args[1]) : 42; // Default to 42
        adder.setFirstVariable(a);
        adder.setSecondVariable(b);
        int result = adder.addAll();
        System.out.println( a + " + " + b + "  = " + result );
    }
}