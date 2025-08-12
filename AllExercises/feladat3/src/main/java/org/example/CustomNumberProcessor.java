package org.example;

import org.example.util.NumberProcessorUtils;

public class CustomNumberProcessor {

    public static void main(String[] args) {
        int[] numbers = {3, 6, 8, 11, 13, 22, 35, 99};
        processNumbers(numbers);
    }

    public static void processNumbers(int[] numbers) {
        int total = NumberProcessorUtils.calculateTotal(numbers);
        displayResult(total);
    }


    private static void displayResult(int total) {
        if (total > 100) {
            String decorated = NumberProcessorUtils.generateDecorativeString();
            System.out.println("!!! Result: " + decorated + total);
        } else {
            NumberProcessorUtils.printHashes();
            System.out.println("Final=" + total);
        }
    }


}




