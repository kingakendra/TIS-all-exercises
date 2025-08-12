package unittest;

import org.example.discountcalculator.DiscountCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    public void testNoDiscount() {
        double discount = calculator.calculateDiscount(55.0, 2);
        assertEquals(0.0, discount, 0.001);
    }

    @Test
    public void test10PercentDiscount() {
        double discount = calculator.calculateDiscount(140.0, 4);
        assertEquals(14.0, discount, 0.001);
    }

    @Test
    public void test5PercentDiscount() {
        double discount = calculator.calculateDiscount(70.0, 12);
        assertEquals(3.5, discount, 0.001);
    }

    @Test
    public void test15PercentDiscount() {
        double discount = calculator.calculateDiscount(300.0, 6);
        assertEquals(45.0, discount, 0.001);
    }


    @Test
    public void testExactly100Amount() {
        double discount = calculator.calculateDiscount(100.0, 3);
        assertEquals(0.0, discount, 0.001);
    }

    @Test
    public void testExactly200AmountWithLessItems() {
        double discount = calculator.calculateDiscount(200.0, 4);
        assertEquals(20.0, discount, 0.001);
    }

    @Test
    public void testExactly200AmountWithEnoughItems() {
        double discount = calculator.calculateDiscount(200.0, 6);
        assertEquals(20.0, discount, 0.001);
    }

    @Test
    public void testExactly10Items() {
        double discount = calculator.calculateDiscount(100.0, 10);
        assertEquals(0.0, discount, 0.001);
    }

    @Test
    public void testMoreThan10ItemsWithLowAmount() {
        double discount = calculator.calculateDiscount(80.0, 11);
        assertEquals(4.0, discount, 0.001);
    }

    @Test
    public void testHighAmountAndHighItemCount() {
        double discount = calculator.calculateDiscount(300.0, 10);
        assertEquals(45.0, discount, 0.001);
    }
}
