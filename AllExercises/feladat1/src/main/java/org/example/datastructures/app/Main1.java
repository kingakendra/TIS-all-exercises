package org.example.datastructures.app;

import org.example.datastructures.linkedlist.LinkedList;

public class Main1 {

    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();


        list.add("car");
        list.add("bus");
        list.add("apple");
        System.out.println("List size (expected 3): " + list.size());


        System.out.println("First element (expected 'car'): " + list.getFirst());


        list.insert(1, "peach");
        System.out.println("Element on index 1. (expected 'peach'): " + list.get(1));


        int index = list.find("bus");
        System.out.println("Index of element bus (expected 2): " + index);


        String removed = list.remove(2);
        System.out.println("Removed element (expected 'bus'): " + removed);

        System.out.println("List elements after removal:");
        for (int i = 0; i < list.size(); i++) {
            String value = list.get(i);
            System.out.println("- " + value + " (expected " + expectedValue(i) + ")");
        }


    }

    private static final String[] EXPECTED_VALUES = {"car", "peach", "apple"};

    private static String expectedValue(int index) {
        if (index < 0 || index >= EXPECTED_VALUES.length) return "unknown";
        return EXPECTED_VALUES[index];
    }
}

