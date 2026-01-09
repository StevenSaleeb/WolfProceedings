
package edu.ncsu.csc216.wolf_proceedings.model.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This test class makes sure that all the methods in SortedList work the way they are supposed to and
 * Each test checks a different part of the class
 * @author Steven Saleeb
 * @author Wali Viqas
 */
class SortedListTest {

	/** 
	 * Make a new empty list each time we need one 
	 * @return a new SortedList
	 * */
    private SortedList<Integer> makeList() {
        return new SortedList<>();
    }
 
    /**
     * Tests that a new list is empty and throws exceptions when accessing elements
     */
    @Test
    void testNewListIsEmpty() {
        SortedList<Integer> list = makeList();
        assertEquals(0, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
    }

	/**
	 * Tests that adding a null element and throws a NullPointerException
	 */
    @Test
    void testAddNull() {
        SortedList<Integer> list = makeList();
        NullPointerException npe = assertThrows(NullPointerException.class, () -> list.add(null));
        assertEquals("Cannot add null element.", npe.getMessage());
    }

    /**
     * Tests that elements are added in sorted order automatically
     */
    @Test
    void testAddInSortedOrder() {
        SortedList<Integer> list = makeList();

        list.add(5);
        list.add(1);
        list.add(3);
        list.add(4);
        list.add(2);

        assertEquals(5, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
        assertEquals(4, list.get(3));
        assertEquals(5, list.get(4));
    }

    /**
     * Tests that adding a duplicate element and throws an IllegalArgumentException
     */
    @Test
    void testAddDuplicate() {
        SortedList<Integer> list = makeList();
        list.add(2);
        list.add(4);
        list.add(6);
        IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () -> list.add(4));
        assertEquals("Cannot add duplicate element.", iae.getMessage());
        assertEquals(3, list.size());
    }

    /**
     * Tests getting elements and index bounds throw exceptions when invalid
     */
    @Test
    void testGetBoundsAndValues() {
        SortedList<Integer> list = makeList();
        list.add(10);
        list.add(5);
        list.add(7); 

        assertEquals(5, list.get(0));
        assertEquals(7, list.get(1));
        assertEquals(10, list.get(2));

        IndexOutOfBoundsException ex1 = assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertEquals("Invalid index.", ex1.getMessage());
        IndexOutOfBoundsException ex2 = assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertEquals("Invalid index.", ex2.getMessage());
    }

    /**
     * Tests that contains and indexOf return correct results for present and absent elements
     */
    @Test
    void testContainsAndIndexOf() {
        SortedList<Integer> list = makeList();
        list.add(3);
        list.add(1);
        list.add(5); 

        assertTrue(list.contains(1));
        assertTrue(list.contains(3));
        assertTrue(list.contains(5));
        assertFalse(list.contains(2));
        assertFalse(list.contains(null)); 

        assertEquals(0, list.indexOf(1));
        assertEquals(1, list.indexOf(3));
        assertEquals(2, list.indexOf(5));
        assertEquals(-1, list.indexOf(2));
        assertEquals(-1, list.indexOf(null));
    }

    /**
     * Tests removing elements from head, middle and tail and that size updates correctly
     */
    @Test
    void testRemoveHeadMiddleTailAndSizeUpdates() {
        SortedList<Integer> list = makeList();
        list.add(3);
        list.add(1);
        list.add(4);
        list.add(2);

        assertEquals(4, list.size());

        assertEquals(1, list.remove(0));
        assertEquals(3, list.size());
        assertEquals(2, list.get(0)); 

        assertEquals(3, list.remove(1));
        assertEquals(2, list.size());
        assertEquals(2, list.get(0));
        assertEquals(4, list.get(1));

        assertEquals(4, list.remove(1));
        assertEquals(1, list.size());
        assertEquals(2, list.get(0));

        assertEquals(2, list.remove(0));
        assertEquals(0, list.size());
    }

    /**
     * Tests that removing with invalid throws an IndexOutOfBoundsException
     */
    @Test
    void testRemoveBadIndex() {
        SortedList<Integer> list = makeList();
        list.add(2);
        IndexOutOfBoundsException ex1 = assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertEquals("Invalid index.", ex1.getMessage());
        IndexOutOfBoundsException ex2 = assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
        assertEquals("Invalid index.", ex2.getMessage());
    }

    /**
     * Tests that the list remains sorted after adding many elements
     */
    @Test
    void testSortedAfterManyAdds() {
        SortedList<Integer> list = makeList();
        int[] vals = { 9, 1, 8, 2, 7, 3, 6, 4, 5 };
        for (int v : vals) list.add(v);

        for (int i = 0; i < list.size(); i++) {
            assertEquals(i + 1, list.get(i));
        }
    }

}
