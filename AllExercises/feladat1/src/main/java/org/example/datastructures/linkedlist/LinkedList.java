package org.example.datastructures.linkedlist;


import java.util.NoSuchElementException;

public class LinkedList<T> {
    private static class Node<T> {
        private T value;
        private Node<T> next;

        Node(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }

        public void setValue(T value) {
            this.value = value;
        }

        public Node<T> getNext() {
            return next;
        }

        public void setNext(Node<T> next) {
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size = 0;


    public int size() {
        return size;
    }


    public void add(T value) {
        Node<T> newNode = new Node<>(value);
        if (head == null) {

            head = tail = newNode;
        } else {

            tail.setNext(newNode);
            tail = newNode;
        }


        size++;
    }


    public void insert(int index, T value) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Invalid index " + index + ". Valid range: 0 to " + size);

        Node<T> newNode = new Node<>(value);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
            if (size == 0) {
                tail = newNode;
            }
        } else if (index == size) {
            tail.setNext(newNode);
            tail = newNode;
        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }


    public T get(int index) {
        if (index < 0 || index >= size)
            throw new NoSuchElementException("Index: " + index + ", Size: " + size);

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }


    public T getFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        return head.value;
    }


    public T getLast() {

        if (tail == null) throw new NoSuchElementException("List is empty");
        return tail.value;

    }


    public int find(T value) {
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            if ((value == null && current.value == null) || (value != null && value.equals(current.value))) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }


    public T remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);

        Node<T> removed;
        if (index == 0) {
            removed = head;
            head = head.next;
            if (size == 1) {
                tail = null;
            }
        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            removed = current.next;
            current.next = removed.next;
            if (index == size - 1) {
                tail = current;
            }
        }
        size--;
        return removed.value;
    }
}


