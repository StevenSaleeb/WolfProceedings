
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.session.Session;

/**
 * This is a test class for the AcceptedItem class and it contains unit tests for all the methods in the AcceptedItem class and 
 * each test ensures that the methods work correctly and behaves as expected
 * @author Steven Saleeb
 * @author Wali Viqas
 */
public class AcceptedItemTest {

	/**
	 * Tests that a valid AcceptedItem is created correctly with the right values
	 */
	@Test
    public void testConstructorValid() {
        AcceptedItem a = new AcceptedItem("Paper", "Alice", "Title", 10) { };
        assertEquals("Paper", a.getType());
        assertEquals("Alice", a.getAuthors());
        assertEquals("Title", a.getTitle());
        assertEquals(10, a.getDuration());
        assertNull(a.getSession());
    }

	/**
	 * Tests that AcceptedItem correctly handles minimum and maximum duration limits
	 */
    @Test
    public void bounds() {
        AcceptedItem a = new AcceptedItem("Paper", "A", "T", AcceptedItem.MIN_DURATION) { };
        assertEquals(AcceptedItem.MIN_DURATION, a.getDuration());
        AcceptedItem b = new AcceptedItem("Paper", "A", "T", AcceptedItem.MAX_DURATION) { };
        assertEquals(AcceptedItem.MAX_DURATION, b.getDuration());
    }

    /**
     * Tests that setter methods correctly update all AcceptedItem fields
     */
    @Test
    public void testSetters() {
        AcceptedItem a = new AcceptedItem("Paper", "Auth", "T", 10) { };
        a.setType("Panel");
        a.setAuthors("New Auth");
        a.setTitle("New Title");
        a.setDuration(40);
        assertEquals("Panel", a.getType());
        assertEquals("New Auth", a.getAuthors());
        assertEquals("New Title", a.getTitle());
        assertEquals(40, a.getDuration());
    }

    /**
     * Tests that invalid inputs for setters throw the correct exceptions
     */
    @Test
    public void testSetters2() {
        AcceptedItem a = new AcceptedItem("Paper", "Auth", "T", 10) { };
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setType(null)).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setType("")).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setAuthors(null)).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setAuthors("")).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setTitle(null)).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setTitle("")).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setDuration(AcceptedItem.MIN_DURATION - 1)).getMessage());
        assertEquals("Invalid accepted item.", assertThrows(IllegalArgumentException.class, () -> a.setDuration(AcceptedItem.MAX_DURATION + 1)).getMessage());
    }

    /**
     * Tests that compareTo works correctly for sorting and handles null safely
     */
    @Test
    public void testCompare() {
        AcceptedItem a = new AcceptedItem("Paper", "Alice", "A", 10) { };
        AcceptedItem b = new AcceptedItem("Paper", "Bob", "B", 10) { };
        AcceptedItem c = new AcceptedItem("Paper", "Alice", "B", 10) { };
        AcceptedItem d = new AcceptedItem("Paper", "Alice", "A", 10) { };

        assertTrue(a.compareTo(b) < 0);
        assertTrue(b.compareTo(a) > 0);
        assertTrue(a.compareTo(c) < 0);
        assertEquals(0, a.compareTo(d));
        assertThrows(NullPointerException.class, () -> a.compareTo(null));
    }

    /**
     * Tests that the toString method returns the correct formatted string
     */
    @Test
    public void testToString() {
        AcceptedItem a = new AcceptedItem("Paper", "Alice; Bob", "Cool", 25) { }; 
        assertEquals("Paper|Alice; Bob|Cool|25", a.toString());
    }

    /**
     * Tests that adding or removing a null session does not change the AcceptedItem
     */
    @Test
    public void testSessionNo() {
        AcceptedItem a = new AcceptedItem("Paper", "A", "T", 10) { };
        assertThrows(IllegalArgumentException.class, () -> a.addSession(null));
        assertNull(a.getSession());
    }
    
    /**
     * Tests that an item to a session and then removing it
     */
    @Test
    public void testAddAndRemoveSession() {
        AcceptedItem item = new AcceptedItem("Paper", "Alice", "My Title", 10) { };
        assertNull(item.getSession());
        Session session = new Session("Morning Session", 60);
        item.addSession(session);

        assertEquals(session, item.getSession());
        assertEquals(60 - 10, session.getRemainingCapacity());

        assertThrows(IllegalArgumentException.class, () -> item.addSession(session));
        assertEquals(session, item.getSession());

        item.removeSession();
        assertNull(item.getSession());
    }

}
