
package edu.ncsu.csc216.wolf_proceedings.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.conference.Conference;

/**
 * This is a test class for the ConferenceReader class and it contains unit
 * tests for all the methods in the ConferenceReader class and each test ensures
 * that the methods work correctly and behaves as expected
 * 
 * @author Steven Saleeb
 * @author Wali Viqas
 */
class ConferenceReaderTest {
	
	/**
     * Tests that passing a null File reference to readConferenceFile throws 
     * an IAE with a message.
     */
    @Test 
    public void testNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> ConferenceReader.readConferenceFile(null));
        assertEquals("Unable to load file.", e.getMessage());
    }

    /**
     * Tests that attempting to read a file that does not exist
     * throws an IAE with a message
     */
    @Test
    public void testMissing() {
        File missing = new File("no_such_file_12345.txt");
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> ConferenceReader.readConferenceFile(missing));
        assertEquals("Unable to load file.", e.getMessage());
    }
 
    /**
     * Tests that an empty file causes readConferenceFile to throw an IAE with 
     * a message
     * @throws Exception if an error occurs while writing the test file 
     */
    @Test
    public void testEmpty() throws Exception {
        Path path = Files.createTempFile("empty", ".txt");
        File f = new File(path.toString());
        Files.write(path, "".getBytes(StandardCharsets.UTF_8));

        NoSuchElementException e = assertThrows(NoSuchElementException.class, () -> ConferenceReader.readConferenceFile(f)); 
        assertEquals("No line found", e.getMessage());
    }

    /**
     * Tests that a valid conference file with two sessions and an unassigned
     * section is loaded, and that invalid or unexpected items are handled
     * @throws Exception if an error occurs while writing the test file
     */
    @Test
    public void testLoadsSessions() throws Exception {
        String data = "SIGCSE Technical Symposium 2020\n" + "# Security,75\n" + "* Paper|Alice; Bob|First Talk|25\n" + "* Panel|Carol|Panel One\n"
                + "# Teaching,40\n" + "* LightningTalk|Dan|LT One\n" + "# +++\n" + "* Paper|Eve|Unassigned Paper|10\n"
                + "* Paper|Finn|Another Unassigned\n";

        Path path = Files.createTempFile("ok", ".txt");
        File f = new File(path.toString());
        Files.write(path, data.getBytes(StandardCharsets.UTF_8));

        Conference c = ConferenceReader.readConferenceFile(f);

        assertEquals("SIGCSE Technical Symposium 2020", c.getConferenceName());

        String[][] sessions = c.getSessionsAsArray();
        assertEquals(2, sessions.length);
        assertEquals("Security", sessions[0][0]);
        assertEquals("75", sessions[0][1]);
        assertEquals("Teaching", sessions[1][0]);
        assertEquals("40", sessions[1][1]);

        String[][] s = c.getAcceptedItemsInSessionAsArray(0);
        assertEquals(1, s.length);

        String[][] s1 = c.getAcceptedItemsInSessionAsArray(1);
        assertEquals(1, s1.length);

        String[][] unassigned = c.getAcceptedItemsAsArray();
        assertEquals(4, unassigned.length);
        boolean eve = false, finn = false;
        for (String[] row : unassigned) {
            if ("Eve".equals(row[1]) && "Unassigned Paper".equals(row[2])) {
                eve = true;
            }
            if ("Finn".equals(row[1]) && "Another Unassigned".equals(row[2])) {
                finn = true;
            }
        }
        assertTrue(eve && finn);
    }

    /**
     * Tests that a session with a bad header is ignored while 
     * a later valid session is loaded correctly.
     * @throws Exception if an error occurs while writing the test file
     */
    @Test
    public void testSessionIgnored() throws Exception {
        String data =  "Conf\n" + "# BadHeaderNoComma\n" + "* Paper|X|Bad\n" + "# Good,30\n"
                + "* Paper|A|T\n"  + "# +++\n" + "* Paper|B|U\n";

        Path path = Files.createTempFile("bad_session", ".txt");
        File f = new File(path.toString());
        Files.write(path, data.getBytes(StandardCharsets.UTF_8));

        Conference c = ConferenceReader.readConferenceFile(f);

        String[][] s = c.getSessionsAsArray();
        assertEquals(1, s.length); 
        assertEquals("Good", s[0][0]);

        String[][] item = c.getAcceptedItemsInSessionAsArray(0);
        assertEquals(1, item.length);

        String[][] nonAssigned = c.getAcceptedItemsAsArray();
        assertEquals(2, nonAssigned.length);
    }

    /**
     * Tests that invalid accepted items in both sessions and the 
     * unassigned section are ignored, and that only valid items
     * would be considered.
     * @throws Exception if an error occurs while writing the test file
     */
    @Test
    public void testItemsIgnored() throws Exception {
        String data = "Conf\n" + "# S,20\n" + "* Paper|Ok Author|Good Paper|15\n" + "* Paper|Too|Many|Fields|99|extra\n" + "* Panel|Just Author|Just Title\n"
                + "* BadType|Z|Q\n" + "# +++\n" + "* Paper|UA|Unassigned OK\n" + "* LightningTalk|UA2|LT OK\n"
                + "* Panel|N|MissingOneField\n"; 

        Path path = Files.createTempFile("bad_items", ".txt");
        File f = new File(path.toString());
        Files.write(path, data.getBytes(StandardCharsets.UTF_8));

        Conference c = ConferenceReader.readConferenceFile(f);

        String[][] item = c.getAcceptedItemsInSessionAsArray(0);
        assertEquals(1, item.length);
        boolean paper = false, panel = false;
        for (String[] row : item) {
            if ("Paper".equals(row[0]) && "Ok Author".equals(row[1]) && "Good Paper".equals(row[2])) {
                paper = true;
            } 
            if ("Panel".equals(row[0]) && "Just Author".equals(row[1]) && "Just Title".equals(row[2])) {
                panel = true;
            }
        }
        assertFalse(paper && panel);

        String[][] nonAssigned = c.getAcceptedItemsAsArray();
        assertEquals(4, nonAssigned.length);
        boolean ua1 = false, ua2 = false;
        for (String[] row : nonAssigned) {
            if ("Paper".equals(row[0]) && "UA".equals(row[1]) && "Unassigned OK".equals(row[2])) {
                ua1 = true;
            }
            if ("LightningTalk".equals(row[0]) && "UA2".equals(row[1]) && "LT OK".equals(row[2])) {
                ua2 = true;
            }
        }
        assertTrue(ua1 && ua2); 
    }

    /**
     * Tests that paper durations, when they are present, are read and stored
     * correctly, and that papers without explicit durations are also handled
     * as expected.
     * @throws Exception if an error occurs while writing the test file
     */
    @Test  
    public void testPaperDuration() throws Exception {
        String data = "Conf\n" + "# S,50\n" + "* Paper|A|With Duration|20\n"  + "* Paper|B|No Duration\n" + "# +++\n"
                + "* Paper|C|Unassigned With Duration|30\n" + "* Paper|D|Unassigned No Duration\n";

        Path path = Files.createTempFile("durations", ".txt");
        File f = new File(path.toString());
        Files.write(path, data.getBytes(StandardCharsets.UTF_8)); 

        Conference c = ConferenceReader.readConferenceFile(f);

        String[][] item = c.getAcceptedItemsInSessionAsArray(0);
        assertEquals(2, item.length);
        boolean a = false, b = false;
        for (String[] row : item) {
            if ("A".equals(row[1]) && "With Duration".equals(row[2]) && "20".equals(row[3])) {
                a = true;
            }
            if ("B".equals(row[1]) && "No Duration".equals(row[2])) {
                b = true;
            }
        }
        assertTrue(a && b);

        String[][] unassigned = c.getAcceptedItemsAsArray();
        assertEquals(4, unassigned.length);
        boolean cee = false, d = false;
        for (String[] row : unassigned) {
            if ("C".equals(row[1]) && "Unassigned With Duration".equals(row[2]) && "30".equals(row[3])) {
                cee = true;
            }
            if ("D".equals(row[1]) && "Unassigned No Duration".equals(row[2])) {
                d = true;
            }
        }
        assertTrue(cee && d);
    }
    
    
    /**
     * Tests that the items and sessions are added correctly 
     * with the right elements
     * @throws Exception if an error occurs while writing the test file
     */
    @Test
    public void testConf1() throws Exception { 
    	
    	String[][] sessions = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getSessionsAsArray(); 
    	assertEquals(5, sessions.length);
    	
    	String[][] sessionItem1 = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getAcceptedItemsInSessionAsArray(0); 
    	String[][] sessionItem2 = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getAcceptedItemsInSessionAsArray(1); 
    	String[][] sessionItem3 = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getAcceptedItemsInSessionAsArray(2); 
    	String[][] sessionItem4 = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getAcceptedItemsInSessionAsArray(3); 
    	String[][] sessionItem5 = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getAcceptedItemsInSessionAsArray(4); 
    	String[][] items = ConferenceReader.readConferenceFile(new File("test-files/conference1.txt")).getAcceptedItemsAsArray(); 

    	
    	assertEquals(4, sessionItem1.length);
    	assertEquals(1, sessionItem2.length);
    	assertEquals(0, sessionItem3.length);
    	assertEquals(3, sessionItem4.length);
    	assertEquals(3, sessionItem5.length);
    	assertEquals(15, items.length);
    	assertEquals("Student Experiences", items[1][4]);

    	
    }
	
}
