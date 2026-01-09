
package edu.ncsu.csc216.wolf_proceedings.model.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

/**
 * This test class makes sure that all the methods in SwapList work the way they
 * are supposed to. Each test checks a different feature of the class.
 * 
 * @author Steven Saleeb
 * @author Wali Viqas
 */
public class SwapListTest {

	/**
	 * Tests that a new SwapList starts empty and throws exceptions for invalid
	 * access
	 */
	@Test
	public void testNewList() {
		SwapList<Integer> s = new SwapList<>();
		assertEquals(0, s.size());
		assertThrows(IndexOutOfBoundsException.class, () -> s.get(0));
		assertThrows(IndexOutOfBoundsException.class, () -> s.remove(0));
	}

	/**
	 * Tests that adding null throws a NullPointerException
	 */
	@Test
	public void testAddNull() {
		SwapList<Integer> s = new SwapList<>();
		assertThrows(NullPointerException.class, () -> s.add(null));
	}

	/**
	 * Tests adding and getting elements works correctly
	 */
	@Test
	public void testAddGet() {
		SwapList<Integer> s = new SwapList<>();
		s.add(10);
		s.add(20);
		s.add(30);
		assertEquals(3, s.size());
		assertEquals(10, s.get(0));
		assertEquals(20, s.get(1));
		assertEquals(30, s.get(2));
	}

	/**
	 * Tests that the list grows properly when adding many elements
	 */
	@Test
	public void testGrow() {
		SwapList<Integer> s = new SwapList<>();
		for (int i = 0; i < 25; i++) {
			s.add(i);
		}
		assertEquals(25, s.size());
		assertEquals(0, s.get(0));
		assertEquals(24, s.get(24));
	}

	/**
	 * Tests removing items from different positions updates size and order
	 * correctly
	 */
	@Test
	public void testRemoveCases() {
		SwapList<Integer> s = new SwapList<>();
		for (int i = 0; i < 5; i++) {
			s.add(i);
		}

		assertEquals(0, s.remove(0));
		assertEquals(4, s.size());
		assertEquals(1, s.get(0));
		assertEquals(2, s.get(1));
		assertEquals(3, s.get(2));
		assertEquals(4, s.get(3));

		assertEquals(2, s.remove(1));
		assertEquals(3, s.size());
		assertEquals(1, s.get(0));
		assertEquals(3, s.get(1));
		assertEquals(4, s.get(2));

		assertEquals(4, s.remove(2));
		assertEquals(2, s.size());
		assertEquals(1, s.get(0));
		assertEquals(3, s.get(1));
	}

	/**
	 * Tests removing items with invalid throws exceptions
	 */
	@Test
	public void testRemoveIndex() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		assertThrows(IndexOutOfBoundsException.class, () -> s.remove(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> s.remove(1));
	}

	/**
	 * Tests moving elements up in the list works correctly
	 */
	@Test
	public void testMoveUp() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		s.add(2);
		s.add(3);

		s.moveUp(0);
		assertEquals(1, s.get(0));
		assertEquals(2, s.get(1));
		assertEquals(3, s.get(2));

		s.moveUp(2);
		assertEquals(1, s.get(0));
		assertEquals(3, s.get(1));
		assertEquals(2, s.get(2));

		s.moveUp(1);
		assertEquals(3, s.get(0));
		assertEquals(1, s.get(1));
		assertEquals(2, s.get(2));
	}

	/**
	 * Tests moving elements down in the list works correctly
	 */
	@Test
	public void testMoveDown() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		s.add(2);
		s.add(3);

		s.moveDown(2);
		assertEquals(1, s.get(0));
		assertEquals(2, s.get(1));
		assertEquals(3, s.get(2));

		s.moveDown(0);
		assertEquals(2, s.get(0));
		assertEquals(1, s.get(1));
		assertEquals(3, s.get(2));

		s.moveDown(1);
		assertEquals(2, s.get(0));
		assertEquals(3, s.get(1));
		assertEquals(1, s.get(2));
	}

	/**
	 * Tests moving elements to the front of the list works correctly
	 */
	@Test
	public void testMoveToFront() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);

		s.moveToFront(0);
		assertEquals(1, s.get(0));
		assertEquals(2, s.get(1));
		assertEquals(3, s.get(2));
		assertEquals(4, s.get(3));

		s.moveToFront(2);
		assertEquals(3, s.get(0));
		assertEquals(1, s.get(1));
		assertEquals(2, s.get(2));
		assertEquals(4, s.get(3));
	}

	/**
	 * Tests moving elements to the back of the list works correctly
	 */
	@Test
	public void testMoveToBack() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);

		s.moveToBack(3);
		assertEquals(1, s.get(0));
		assertEquals(2, s.get(1));
		assertEquals(3, s.get(2));
		assertEquals(4, s.get(3));

		s.moveToBack(1);
		assertEquals(1, s.get(0));
		assertEquals(3, s.get(1));
		assertEquals(4, s.get(2));
		assertEquals(2, s.get(3));
	}

	/**
	 * Tests that getting an invalid index throws an exception
	 */
	@Test
	public void testGetBadIndex() {
		SwapList<Integer> s = new SwapList<>();
		s.add(7);
		assertThrows(IndexOutOfBoundsException.class, () -> s.get(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> s.get(1));
	}

	/**
	 * Tests that the iterator walks through all elements and throws when past the
	 * end
	 */
	@Test
	public void testIterWalk() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		s.add(2);
		s.add(3);

		Iterator<Integer> it = s.iterator();
		assertTrue(it.hasNext());
		assertEquals(1, it.next());
		assertTrue(it.hasNext());
		assertEquals(2, it.next());
		assertTrue(it.hasNext());
		assertEquals(3, it.next());
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, () -> it.next());
	}

	/**
	 * Tests that the iterator remove method works and throws when called
	 * incorrectly
	 */
	@Test
	public void testIterRemove() {
		SwapList<Integer> s = new SwapList<>();
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);

		Iterator<Integer> it = s.iterator();
		assertEquals(1, it.next());
		assertDoesNotThrow(() -> it.remove());
		assertEquals(3, s.size());
		assertEquals(2, s.get(0));
		assertEquals(3, s.get(1));
		assertEquals(4, s.get(2));

		assertEquals(2, it.next());
		assertDoesNotThrow(() -> it.remove());
		assertEquals(2, s.size());
		assertEquals(3, s.get(0));
		assertEquals(4, s.get(1));

		assertThrows(IllegalStateException.class, () -> it.remove());
	}

}
