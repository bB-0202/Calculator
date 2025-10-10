package com.haegerconsulting.calculatorengines;

public class Adder {

    private int a;
    private int b;

    public void setFirstVariable(int value) {
        a = value;
    }

    public void setSecondVariable(int value) {
        b = value;
    }

    public int addAll() {
        return a + b;
    }
}