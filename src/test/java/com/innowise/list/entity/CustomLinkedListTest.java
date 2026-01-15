package com.innowise.list.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomLinkedListTest {

    private CustomLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new CustomLinkedList<>();
    }

    @Test
    void size_emptyList() {
        assertEquals(0, list.size());
    }

    @Test
    void size_afterAdds() {
        list.addFirst(1);
        list.addLast(2);
        assertEquals(2, list.size());
    }

    @Test
    void addFirst_toEmptyList() {
        list.addFirst(10);
        assertAll(
                () -> assertEquals(10, list.getFirst()),
                () -> assertEquals(10, list.getLast()),
                () -> assertEquals(1, list.size())
        );
    }

    @Test
    void addFirst_toNonEmptyList() {
        list.addFirst(1);
        list.addFirst(2);
        assertAll(
                () -> assertEquals(2, list.getFirst()),
                () -> assertEquals(1, list.getLast()),
                () -> assertEquals(2, list.size())
        );
    }

    @Test
    void addLast_toEmptyList() {
        list.addLast(5);
        assertAll(
                () -> assertEquals(5, list.getFirst()),
                () -> assertEquals(5, list.getLast()),
                () -> assertEquals(1, list.size())
        );
    }

    @Test
    void addLast_toNonEmptyList() {
        list.addLast(1);
        list.addLast(2);
        assertAll(
                () -> assertEquals(1, list.getFirst()),
                () -> assertEquals(2, list.getLast()),
                () -> assertEquals(2, list.size())
        );
    }

    @Test
    void add_byIndex_zero() {
        list.add(0, 100);
        assertAll(
                () -> assertEquals(100, list.getFirst()),
                () -> assertEquals(100, list.getLast()),
                () -> assertEquals(1, list.size())
        );
    }

    @Test
    void add_byIndex_middle() {
        list.addLast(1);
        list.addLast(3);
        list.add(1, 2);
        assertAll(
                () -> assertEquals(1, list.get(0)),
                () -> assertEquals(2, list.get(1)),
                () -> assertEquals(3, list.get(2)),
                () -> assertEquals(3, list.size())
        );
    }

    @Test
    void add_byIndex_end() {
        list.addLast(1);
        list.add(1, 2);
        assertAll(
                () -> assertEquals(1, list.getFirst()),
                () -> assertEquals(2, list.getLast()),
                () -> assertEquals(2, list.size())
        );
    }

    @Test
    void add_byIndex_invalidLow() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(-1, 1));
    }

    @Test
    void add_byIndex_invalidHigh() {
        list.addFirst(1);
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(2, 1));
    }

    @Test
    void getFirst_normal() {
        list.addLast(10);
        assertEquals(10, list.getFirst());
    }

    @Test
    void getFirst_emptyList() {
        assertThrows(IndexOutOfBoundsException.class,
                list::getFirst);
    }

    @Test
    void getLast_normal() {
        list.addLast(20);
        assertEquals(20, list.getLast());
    }

    @Test
    void getLast_emptyList() {
        assertThrows(IndexOutOfBoundsException.class,
                list::getLast);
    }

    @Test
    void get_byIndex() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        assertAll(
                () -> assertEquals(1, list.get(0)),
                () -> assertEquals(2, list.get(1)),
                () -> assertEquals(3, list.get(2))
        );
    }

    @Test
    void get_invalidIndex() {
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(5));
    }

    @Test
    void removeFirst_singleElement() {
        list.addLast(1);
        int removed = list.removeFirst();
        assertAll(
                () -> assertEquals(1, removed),
                () -> assertEquals(0, list.size()),
                () -> assertEquals("", list.toString())
        );
    }

    @Test
    void removeFirst_multipleElements() {
        list.addLast(1);
        list.addLast(2);
        int removed = list.removeFirst();
        assertAll(
                () -> assertEquals(1, removed),
                () -> assertEquals(1, list.size()),
                () -> assertEquals(2, list.getFirst())
        );
    }

    @Test
    void removeLast_singleElement() {
        list.addLast(5);
        int removed = list.removeLast();
        assertAll(
                () -> assertEquals(5, removed),
                () -> assertEquals(0, list.size())
        );
    }

    @Test
    void removeLast_multipleElements() {
        list.addLast(1);
        list.addLast(2);
        int removed = list.removeLast();
        assertAll(
                () -> assertEquals(2, removed),
                () -> assertEquals(1, list.size()),
                () -> assertEquals(1, list.getLast())
        );
    }

    @Test
    void remove_byIndex_middle() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        int removed = list.remove(1);
        assertAll(
                () -> assertEquals(2, removed),
                () -> assertEquals(2, list.size()),
                () -> assertEquals(1, list.get(0)),
                () -> assertEquals(3, list.get(1))
        );
    }

    @Test
    void remove_byIndex_zero() {
        list.addLast(1);
        list.addLast(2);
        int removed = list.remove(0);
        assertAll(
                () -> assertEquals(1, removed),
                () -> assertEquals(2, list.getFirst()),
                () -> assertEquals(1, list.size())
        );
    }

    @Test
    void remove_byIndex_last() {
        list.addLast(1);
        list.addLast(2);
        int removed = list.remove(list.size() - 1);
        assertAll(
                () -> assertEquals(2, removed),
                () -> assertEquals(1, list.size()),
                () -> assertEquals(1, list.getLast())
        );
    }

    @Test
    void remove_byIndex_invalid() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(0));
    }

    @Test
    void toString_emptyList() {
        assertEquals("", list.toString());
    }

    @Test
    void toString_multipleElements() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        assertAll(
                () -> assertEquals("1 2 3", list.toString()),
                () -> assertEquals(3, list.size())
        );
    }
}
