package com.example.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.model.Calculator;

@SpringBootTest
public class CalculatorTest {

    @Test
    public void testAdd() {
        Calculator cal = new Calculator();
        int actualValue = cal.add(10, 20);
        int expectedValue = 30;

        Assertions.assertEquals(expectedValue, actualValue);
    }
@Test
    public void testAdd1() {
        Calculator cal = new Calculator();
        int actualValue = cal.mul(10, 20);
        int expectedValue = 200;

        Assertions.assertEquals(expectedValue, actualValue);
    }
}
