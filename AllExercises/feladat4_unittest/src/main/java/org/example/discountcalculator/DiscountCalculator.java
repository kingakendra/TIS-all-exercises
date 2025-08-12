package org.example.discountcalculator;

public class DiscountCalculator {

    public double calculateDiscount(double totalAmount, int numberOfItems) {
        if (totalAmount > 200 && numberOfItems > 5) {
            return totalAmount * 0.15;
        } else if (totalAmount > 100) {
            return totalAmount * 0.10;
        } else if (numberOfItems > 10) {
            return totalAmount * 0.05;
        }
        return 0.0;
    }
}