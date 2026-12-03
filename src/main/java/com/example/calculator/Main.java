package com.example.calculator;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        double a = 10, b = 3;
        System.out.println("Сложение: " + calc.add(a, b));
        System.out.println("Вычитание: " + calc.subtract(a, b));
        System.out.println("Умножение: " + calc.multiply(a, b));
        System.out.println("Деление: " + calc.divide(a, b));
    }
}

