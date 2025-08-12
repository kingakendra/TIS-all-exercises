package org.example.datastructures.app;

import org.example.datastructures.linkedlist.DoublyLinkedList;

public class Main2 {

    public static void main(String[] args) {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();

        list.add("apple");
        list.add("peach");
        list.add("chocolate");
        System.out.println("List size (expected 3): " + list.size());


        System.out.println("First element (expected 'apple'): " + list.getFirst());
        System.out.println("Last element (expected 'chocolate'): " + list.getLast());


        list.insert(1, "strawberry");
        System.out.println("Element on index 1. (expected 'strawberry'): " + list.get(1));


        int index = list.find("peach");
        System.out.println("Index of element peach (expected 2): " + index);


        String removed = list.remove(2);
        System.out.println("Removed element (expected 'peach'): " + removed);


        System.out.println("List elements after removal:");
        for (int i = 0; i < list.size(); i++) {
            String value = list.get(i);
            System.out.println("- " + value + " (expected " + expectedValue(i) + ")");
        }

    }

    private static final String[] EXPECTED_VALUES = {"apple", "strawberry", "chocolate"};

    private static String expectedValue(int index) {
        if (index < 0 || index >= EXPECTED_VALUES.length) return "unknown";
        return EXPECTED_VALUES[index];
    }
}

