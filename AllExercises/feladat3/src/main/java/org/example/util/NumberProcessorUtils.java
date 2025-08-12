package org.example.util;

public final class NumberProcessorUtils {
    private NumberProcessorUtils() {
    }

    public static int calculateTotal(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            if (isEven(number)) {
                total += number;
            } else if (!isEven(number) && isDivisibleByThree(number)) {
                total -= number;
            } else {
                total += number * 2;
            }
        }
        return total;
    }

    private static boolean isEven(int number) {
        return number % 2 == 0;
    }

    private static boolean isDivisibleByThree(int number) {
        return number % 3 == 0;
    }

    public static String generateDecorativeString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            builder.append("*");
            if (i % 2 == 0) {
                builder.append(i);
            }
        }
        return builder.toString();
    }

    public static void printHashes() {
        for (int i = 0; i < 3; i++) {
            System.out.print("#");
            if (i == 2) {
                System.out.println(" Done.");
            }
        }
    }
}
