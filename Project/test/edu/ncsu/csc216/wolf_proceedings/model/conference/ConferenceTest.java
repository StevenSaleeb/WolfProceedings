
package edu.ncsu.csc216.wolf_proceedings.model.conference;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;


/**
 * This is a test class for the Conference class and it contains unit tests for all the methods in the Conference class and 
 * each test ensures that the methods work correctly and behaves as expected
 * @author Wali Viqas
 * @author Steven Saleeb
 */
class ConferenceTest {

	/**
	 * Tests that a Conference is created with the correct name and that the changed
	 * flag is true
	 */
	@Test
    void testCreateConference() {
        Conference c = new Conference("MyConf");
        assertEquals("MyConf", c.getConferenceName());
        assertTrue(c.isChanged()); 
    }

	/**
	 * Tests that renaming the Conference with a null or empty name
	 * throws an IAE and does not change the name.
	 */
    @Test
    void testRenameInvalid() {
        Conference c = new Conference("Good");
        assertThrows(IllegalArgumentException.class, () -> c.setConferenceName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setConferenceName(""));
        assertEquals("Good", c.getConferenceName());
    }

    /**
     * Tests that the changed flag can be toggled on and off 
     * using the setChanged method
     */
    @Test
    void testChangeFlag() {
        Conference c = new Conference("X");
        c.setChanged(false);
        assertFalse(c.isChanged());
        c.setChanged(true);
        assertTrue(c.isChanged());
    }

    /**
     * Tests that adding a null Sessions results in an IAE with a message
     */
    @Test
    void testAddSessionNull() {
        Conference c = new Conference("C");
        NullPointerException e = assertThrows(NullPointerException.class, () -> c.addSession(null));
        assertEquals("Invalid session.", e.getMessage());
    }

    /**
     * Tests adding a Session, retrieving it by index.
     * and then removing it from the Conference
     */
    @Test
    void testAddGetRemoveSession() {
        Conference c = new Conference("C");
        Session s = new Session("A", 60);
        int i = c.addSession(s);
        assertEquals(s, c.getSession(i));
        c.removeSession(i);
        assertEquals(0, c.getSessionsAsArray().length);
    }

    /**
     * Tests editing a Session at valid and invalid indices,
     * handling null new Sessions
     */
    @Test
    void testEditSessionBasics() {
        Conference c = new Conference("C");
        c.addSession(new Session("A", 60));
        c.addSession(new Session("B", 30));

        assertThrows(IndexOutOfBoundsException.class, () -> c.editSession(-1, new Session("X", 10)));
        assertThrows(IndexOutOfBoundsException.class, () -> c.editSession(2, new Session("X", 10)));

        NullPointerException npe = assertThrows(NullPointerException.class, () -> c.editSession(0, null));
        assertEquals("Invalid session.", npe.getMessage());

        int newIdx = c.editSession(0, new Session("C", 45));
        assertTrue(newIdx >= 0);
        assertTrue(c.isChanged());
    }

    /**
     * Tests that attempting to edit a Session with the same Session
     * object is treated as invalid 
     */
    @Test
    void testEditSessionSameIsInvalid() {
        Conference c = new Conference("C");
        Session s = new Session("A", 60);
        c.addSession(s);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> c.editSession(0, c.getSession(0)));
        assertEquals("Invalid session.", e.getMessage());
    }

    /**
     * Tests that adding a null AcceptedItem results in an IAE with a message
     */
    @Test
    void testAddAcceptedItemNull() {
        Conference c = new Conference("C");
        NullPointerException e = assertThrows(NullPointerException.class, () -> c.addAcceptedItem(null));
        assertEquals("Invalid accepted item.", e.getMessage());
    }

    /**
     * Tests adding a valid AcceptedItem and verifies the details 
     * returned by getAcceptedItermsAsArray
     */
    @Test
    void testAddAcceptedItemAndList() {
        Conference c = new Conference("C");
        AcceptedItem p = new Paper("Alice", "T1");
        c.addAcceptedItem(p);
        String[][] arr = c.getAcceptedItemsAsArray();
        assertEquals(1, arr.length);
        assertEquals("Paper", arr[0][0]);
        assertEquals("Alice", arr[0][1]);
        assertEquals("T1", arr[0][2]);
    }

    /**
     * Tests editing AcceptedItem entries at valid and invalid indices, 
     * handling null and duplicate items, and verifying that changes are 
     * reflected in the AcceptedItem 
     */
    @Test
    void testEditAcceptedItemBasics() {
        Conference c = new Conference("C");
        AcceptedItem p1 = new Paper("A", "T1");
        AcceptedItem p2 = new Paper("B", "T2");
        c.addAcceptedItem(p1);
        c.addAcceptedItem(p2);

        assertThrows(IndexOutOfBoundsException.class, () -> c.editAcceptedItem(-1, new Paper("X", "Y")));
        assertThrows(IndexOutOfBoundsException.class, () -> c.editAcceptedItem(2, new Paper("X", "Y")));

        NullPointerException e1 = assertThrows(NullPointerException.class, () -> c.editAcceptedItem(0, null));
        assertEquals("Invalid accepted item.", e1.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> c.editAcceptedItem(0, p1));
        assertEquals("Invalid accepted item.", e2.getMessage());

        c.editAcceptedItem(0, new Paper("A2", "T1b"));
        String[][] arr = c.getAcceptedItemsAsArray();
        boolean found = false;
        for (String[] row : arr) {
            if ("A2".equals(row[1]) && "T1b".equals(row[2])) found = true;
        }
        assertTrue(found);
        assertTrue(c.isChanged());
    }

    /**
     * Tests removing an AcceptedItem from the Conference and ensures the list becomes empty
     */
    @Test
    void testRemoveAcceptedItem() {
        Conference c = new Conference("C");
        c.addAcceptedItem(new Paper("A", "T1"));
        c.removeAcceptedItem(0);
        assertEquals(0, c.getAcceptedItemsAsArray().length);
    }

    /**
     * Tests adding an AcceptedItem to a Session, checking that it appears in the Session list,
     * and then removing it again
     */
    @Test
    void testAddToSessionAndRemove() {
        Conference c = new Conference("C");
        c.addSession(new Session("S", 30));
        c.addAcceptedItem(new Paper("A", "T1"));

        c.addItemToSession(0, 0);
        String[][] inSession = c.getAcceptedItemsInSessionAsArray(0);
        assertEquals(1, inSession.length);
        assertEquals("Paper", inSession[0][0]);

        c.removeItemFromSession(0, 0);
        assertEquals(0, c.getAcceptedItemsInSessionAsArray(0).length);
    }

    /**
     * Tests that getSessionsAsArray returns the correct information 
     * for each Session in the Conference
     */
    @Test
    void testSessionsArrayLooksRight() {
        Conference c = new Conference("C");
        c.addSession(new Session("S1", 45));
        c.addSession(new Session("S2", 30));
        String[][] a = c.getSessionsAsArray();
        assertEquals(2, a.length);
        assertEquals("S1", a[0][0]);
        assertEquals("45", a[0][1]);
        assertNotNull(a[0][2]);
    }

}
