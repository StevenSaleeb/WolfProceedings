
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This is a test class for the Paper class and it contains unit tests for all the methods in the Paper class and 
 * each test ensures that the methods work correctly and behaves as expected
 * @author Wali Viqas
 * @author Steven Saleeb
 */
public class PaperTest { 

	/**
	 * Tests that a Paper created with default duration
	 */
	@Test
	public void testDefaultDuration() {
        Paper p = new Paper("Amy Baer; Andrew DeOrio", "A Longitudinal View of Gender Balance in a Large Computer Science Program");

        assertEquals("Paper|Amy Baer; Andrew DeOrio|A Longitudinal View of Gender Balance in a Large Computer Science Program", p.toString());
    }

	/**
	 * Tests that a Paper with a custom duration 
	 */
    @Test
    public void testCustomDurationToString() {
        Paper p = new Paper("Valdemar Švábenský; Jan Vykopal; Pavel Čeleda", "What Are Cybersecurity Education Papers About? A Systematic Literature Review of SIGCSE and ITiCSE Conferences",
                            25);

        assertEquals("Paper|Valdemar Švábenský; Jan Vykopal; Pavel Čeleda|What Are Cybersecurity Education Papers About? A Systematic Literature Review of SIGCSE and ITiCSE Conferences|25",
                     p.toString());
    }

    /**
     * Tests that constructing a Paper with null authors throws an IllegalArgumentException
     */
    @Test
    public void testNullAuthors() {
        assertThrows(IllegalArgumentException.class, () -> new Paper(null, "Some Title"));
        assertThrows(IllegalArgumentException.class, () -> new Paper(null, "Some Title", 20));
    }

    /**
     * Tests that constructing a Paper with a null title throws an IllegalArgumentException
     */
    @Test
    public void testNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> new Paper("Alice; Bob", null));
        assertThrows(IllegalArgumentException.class, () -> new Paper("Alice; Bob", null, 20));
    }

}
