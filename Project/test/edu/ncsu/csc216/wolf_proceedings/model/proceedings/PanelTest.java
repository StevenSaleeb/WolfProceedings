
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This is a test class for the Panel class and it contains unit tests for all the methods in the Panel class and 
 * each test ensures that the methods work correctly and behaves as expected
 * @author Steven Saleeb
 * @author Wali Viqas
 */
class PanelTest {

	/**
	 * Tests that a Panel object is created correctly and its toString method returns the expected format
	 */
	@Test
	public void testConstructorAndToString() {
		Panel p = new Panel("Thomas W. Price; Baker Franke; Shuchi Grover; Monica M. McGill",
				"Using Data to Inform Computing Education Research and Practice");

		assertEquals("Panel|Thomas W. Price; Baker Franke; Shuchi Grover; Monica M. McGill|Using Data to Inform Computing Education Research and Practice",
				p.toString());
	}

	/**
	 * Tests that creating a Panel with null authors throws an IllegalArgumentException
	 */
	@Test
	public void testNullAuthorsThrows() {
		assertThrows(IllegalArgumentException.class, () -> new Panel(null, "Some Title"));
	}

	/**
	 * Tests that creating a Panel with a null title throws an IllegalArgumentException
	 */
	@Test
	public void testNullTitleThrows() {
		assertThrows(IllegalArgumentException.class, () -> new Panel("Alice; Bob", null));
	}
}
