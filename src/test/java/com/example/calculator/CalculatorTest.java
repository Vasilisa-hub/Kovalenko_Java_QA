package com.example.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    // ===== Базовые (обязательные) тесты =====

    @Test
    @DisplayName("Сложение: 2 + 3 = 5")
    void addPositive() { assertEquals(5.0, calc.add(2, 3)); }

    @Test
    @DisplayName("Вычитание: 10 - 4 = 6")
    void subtractPositive() { assertEquals(6.0, calc.subtract(10, 4)); }

    @Test
    @DisplayName("Умножение: 6 * 7 = 42")
    void multiplyPositive() { assertEquals(42.0, calc.multiply(6, 7)); }

    @Test
    @DisplayName("Деление: 10 / 2 = 5")
    void dividePositive() { assertEquals(5.0, calc.divide(10, 2)); }

    @Test
    @DisplayName("Негативный: деление на ноль")
    void divideByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    // ===== ДОПОЛНИТЕЛЬНЫЕ ТЕСТЫ (БОНУС) =====

    @Test
    @DisplayName("Сложение отрицательных чисел: -2 + -3 = -5")
    void addNegativeNumbers() { assertEquals(-5.0, calc.add(-2, -3)); }

    @Test
    @DisplayName("Вычитание с отрицательным результатом: 3 - 10 = -7")
    void subtractToNegative() { assertEquals(-7.0, calc.subtract(3, 10)); }

    @Test
    @DisplayName("Умножение на ноль: 100 * 0 = 0")
    void multiplyByZero() { assertEquals(0.0, calc.multiply(100, 0)); }

    @Test
    @DisplayName("Деление дробных чисел: 7.5 / 2.5 = 3")
    void divideDecimals() { assertEquals(3.0, calc.divide(7.5, 2.5)); }

    @Test
    @DisplayName("Деление нуля на число: 0 / 5 = 0")
    void divideZeroByNumber() { assertEquals(0.0, calc.divide(0, 5)); }

    @Test
    @DisplayName("Сложение дробей с плавающей точкой (проверка точности)")
    void addDecimals() { assertEquals(0.3, calc.add(0.1, 0.2), 1e-9); }
}