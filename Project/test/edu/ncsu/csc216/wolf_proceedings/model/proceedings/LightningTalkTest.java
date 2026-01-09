
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This is a test class for the LightningTalk class and it contains unit tests for all the methods in the LightningTalk class and 
 * each test ensures that the methods work correctly and behaves as expected
 * @author Wali Viqas
 * @author Steven Saleeb
 */
class LightningTalkTest {

	/**
	 * Tests that a LightningTalk object is created correctly and its toString method returns the expected format
	 */
	@Test
    void testConstructorAndToString() {
        LightningTalk lt = new LightningTalk( "Kendra Walther; Kate Sonka", "A Study Away Summer Program Addressing Accessibility");
        assertEquals("LightningTalk|Kendra Walther; Kate Sonka|A Study Away Summer Program Addressing Accessibility",
                lt.toString());
    }

	/**
	 * Tests that creating a LightningTalk with null authors throws an IllegalArgumentException
	 */
    @Test
    void testNullAuthors() {
    	assertThrows(IllegalArgumentException.class, () -> new LightningTalk(null, "Some Title"));
    }

    /**
     * Tests that creating a LightningTalk with a null title throws an IllegalArgumentException
     */
    @Test
    void testNullTitle() {
    	assertThrows(IllegalArgumentException.class, () -> new LightningTalk("Alice; Bob", null));
    }

}
