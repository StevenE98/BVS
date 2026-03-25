package com.example;

public class Operations {

    public static int performOperation(String operation, int msgValue) {

        switch (operation) {
            case "ADD":
                return addition(msgValue);
            case "SUBTRACT":
                return subtraction(msgValue);
            case "DOUBLE":
                return leftShift(msgValue);
            case "HALF":
                return rightShift(msgValue);
            default:
                throw new IllegalArgumentException();
        }
    }

    private static int addition(int i) {
        return ++i;
    }

    private static int subtraction(int i) {
        return --i;
    }

    private static int leftShift(int i) {
        return i << 1;
    }

    private static int rightShift(int i) {
        return i >> 1;
    }
}
