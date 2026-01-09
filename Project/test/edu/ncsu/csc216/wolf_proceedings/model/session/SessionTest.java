package edu.ncsu.csc216.wolf_proceedings.model.session;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;

/**
 * This class ensures that the session class is working correctly and tests all the methods in the class.
 */
class SessionTest {

	/** Session instance used for testing */
    private Session session;
    
    /** First accepted item used for testing */
    private AcceptedItem paper1;
    
    /** Second accepted item used for testing */
    private AcceptedItem paper2;

    /**
     * Sets up the test environment before each test method
     */
    @BeforeEach
    void setUp() {
        session = new Session("Security", 60);
        paper1 = new AcceptedItem("Paper", "Alice; Bob", "Cybersecurity Research", 20) { };
        paper2 = new AcceptedItem("Paper", "Charlie; Dave", "Research in Security", 30) { };
    }

    
    /**
     * Tests the constructor of Session and its getter methods
     * Ensures the name, duration, and item list are initialized correctly
     */
    @Test
    void testConstructorAndGetters() {
        assertEquals("Security", session.getName());
        assertEquals(60, session.getDuration());
        assertNotNull(session.getItemList());
        assertEquals(0, session.getItemList().size());
    }

    /**
     * Tests setting the session name and that 
     * valid names are accepted, and invalid names throw IllegalArgumentException.
     */
    @Test
    void testSetName() {
        session.setName("Accessibility");
        assertEquals("Accessibility", session.getName());
        assertThrows(IllegalArgumentException.class, () -> session.setName(null));
        assertThrows(IllegalArgumentException.class, () -> session.setName(""));
    }

    /**
     * Tests setting the session duration and that 
     * valid durations are accepted, and invalid durations throw IllegalArgumentException
     */
    @Test
    void testSetDuration() {
        session.setDuration(90);
        assertEquals(90, session.getDuration());
        assertThrows(IllegalArgumentException.class, () -> session.setDuration(4));
        assertThrows(IllegalArgumentException.class, () -> session.setDuration(121));
    }

    /**
     * Tests adding AcceptedItem objects to the session, and
     * ensures correct addition, capacity checking, and null validation
     */
    @Test
    void testAddAcceptedItem() {
        session.addAcceptedItem(paper1);
        assertEquals(1, session.getItemList().size());
        assertEquals(paper1, session.getItemList().get(0));

        session.addAcceptedItem(paper2);
        assertEquals(2, session.getItemList().size());

        AcceptedItem longPaper = new AcceptedItem("Paper", "Eve", "Very Long Paper", 50) { }; 
        assertThrows(IllegalArgumentException.class, () -> session.addAcceptedItem(longPaper));
        assertThrows(IllegalArgumentException.class, () -> session.addAcceptedItem(null));
    }
 
    /**
     * Tests removing AcceptedItem objects by index and 
     * ensures correct removal and proper handling of invalid indexes
     */
    @Test
    void testRemoveAcceptedItem() {
        session.addAcceptedItem(paper1); 
        session.addAcceptedItem(paper2);
        assertEquals(2, session.getItemList().size());

        session.removeAcceptedItem(0);
        assertEquals(1, session.getItemList().size());
        assertEquals(paper2, session.getItemList().get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> session.removeAcceptedItem(5));
    }

    /**
     * Tests calculation of remaining session capacity and 
     * verifies that adding items reduces the remaining time correctly
     */
    @Test
    void testRemainingCapacity() {
        assertEquals(60, session.getRemainingCapacity());
        session.addAcceptedItem(paper1);
        assertEquals(40, session.getRemainingCapacity());
        session.addAcceptedItem(paper2);
        assertEquals(10, session.getRemainingCapacity());
    }

    /**
     * Tests the string representation of a session including its items
     */
    @Test
    void testToString() {
        session.addAcceptedItem(paper1);
        session.addAcceptedItem(paper2);
        String expected = "# Security,60\n" +
                          "Paper|Alice; Bob|Cybersecurity Research|20\n" +
                          "Paper|Charlie; Dave|Research in Security|30\n";
        assertEquals(expected, session.toString());
    }

    /**
     * Tests the compareTo method of Session and 
     * compares sessions based on their names
     */
    @Test
    void testCompareTo() {
        Session s2 = new Session("Accessibility", 45);
        assertTrue(session.compareTo(s2) > 0);
    }
}
