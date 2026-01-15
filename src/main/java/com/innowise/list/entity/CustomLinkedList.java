package com.innowise.list.entity;

public class CustomLinkedList<T> {
    private static final String ERROR_MESSAGE = "Index out of bounds";
    private static final String EMPTY_STRING = "";
    private static final String SPACE = " ";
    private static final int ZERO_ELEMENT_SIZE = 0;
    private static final int SINGLE_ELEMENT_SIZE = 1;
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public CustomLinkedList() {
        head = null;
        tail = null;
        size = ZERO_ELEMENT_SIZE;
    }

    public int size() {
        return size;
    }

    public void addFirst(T el) {
        if (size == ZERO_ELEMENT_SIZE) {
            head = tail =  new Node<>(el);
        } else {
            Node<T> newNode = new Node<>(el);
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
    }

    public void addLast(T el) {
        if (size == ZERO_ELEMENT_SIZE) {
            head = tail = new Node<>(el);
        } else {
            Node<T> newNode = new Node<>(el);
            tail.next = newNode;
            newNode.prev = tail;
            tail = tail.next;
        }

        size++;
    }

    public void add(int index, T el) {
        if (index < ZERO_ELEMENT_SIZE || index > size) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        if (index == ZERO_ELEMENT_SIZE) {
            addFirst(el);
            return;
        }

        if (index == size) {
            addLast(el);
            return;
        }

        Node<T> current = head;
        Node<T> newNode = new Node<>(el);
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        newNode.prev = current.prev;
        newNode.next = current;
        current.prev.next = newNode;
        current.prev = newNode;

        size++;
    }

    public T getFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        return head.value;
    }

    public T getLast() {
        if (tail == null) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        return tail.value;
    }

    public T get(int index) {
        if (index < ZERO_ELEMENT_SIZE || index >= size) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.value;
    }

    public T removeFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        T value = head.value;

        if(size == SINGLE_ELEMENT_SIZE) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        size--;
        return value;
    }

    public T removeLast() {
        if (tail == null) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        T value = tail.value;

        if (size == SINGLE_ELEMENT_SIZE) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }

        size--;
        return  value;
    }

    public T remove(int index) {
        if (index < ZERO_ELEMENT_SIZE || index >= size) {
            throw new IndexOutOfBoundsException(ERROR_MESSAGE);
        }

        if (index == ZERO_ELEMENT_SIZE) {
            return removeFirst();
        }

        if (index == size - 1) {
            return removeLast();
        }

        Node<T> current = head;
        for(int i = 0; i < index; i++) {
            current = current.next;
        }

        T value = current.value;
        Node<T> prevNode = current.prev;
        prevNode.next = current.next;
        current = current.next;
        current.prev = prevNode;
        size--;

        return value;
    }

    @Override
    public String toString() {
        if (head == null) {
            return EMPTY_STRING;
        }

        StringBuilder stringBuilder = new StringBuilder();
        Node<T> current = head;
        while (current != null) {
            stringBuilder.append(current.value);
            if (current.next != null) {
                stringBuilder.append(SPACE);
            }

            current = current.next;
        }

        return stringBuilder.toString();
    }
}
