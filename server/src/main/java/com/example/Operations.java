package com.example;

public class Operations{

    public static long addition(long a, long b) {
        return a + b;
    }

    public static long subtraction(long a, long b) {
        return a - b;
    }

    public static long multiplication(long a, long b) {
        return a * b;
    }

    public static long division(long a, long b) throws ArithmeticException {
        return a / b;
    }

    public static long factorial(long a) {
        long fact = 1;
        for (int i = 2; i <= a; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static long potentiation(long a, long b){
        return Math.round(Math.pow(a, b));
    }
}
