
package edu.ncsu.csc216.wolf_proceedings.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISortedList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SortedList;

/**
 * This is a test class for the ConferenceWriter class and it contains unit
 * tests for all the methods in the ConferenceWriter class and each test ensures
 * that the methods work correctly and behaves as expected
 * 
 * @author Wali Viqas
 * @author Steven Saleeb
 */
class ConferenceWriterTest {

	/**
	 * Tests writing a conference file that has only a conference name and no
	 * sessions or accepted items.
	 * 
	 * @throws Exception if an error occurs during file writing or reading
	 */
	@Test
	public void testName() throws Exception {
		Path path = Files.createTempFile("conf_out_name_", ".txt");
		File out = new File(path.toString());

		ISortedList<Session> sessions = new SortedList<>();
		ISortedList<AcceptedItem> items = new SortedList<>();

		ConferenceWriter.writeConferenceFile(out, "Wolf Proceedings 2026", sessions, items);

		String text = "";
		Scanner sc = new Scanner(new File(path.toString()), "UTF-8");
		boolean firstLine = true;
		while (sc.hasNextLine()) {
			if (!firstLine) {
				text += "\n";
			}
			text += sc.nextLine();
			firstLine = false;
		}
		sc.close();

		assertTrue(text.startsWith("Wolf Proceedings 2026"));
		assertFalse(text.contains("# +++"));
	}

	/**
	 * Tests writing a conference file with one session that has two accepted items
	 * assigned to it.
	 * 
	 * @throws Exception if an error occurs during file writing or reading
	 */
	@Test
	public void testOneSession() throws Exception {
		Path path = Files.createTempFile("conf_out_one_session_", ".txt");
		File out = new File(path.toString());

		ISortedList<Session> sessions = new SortedList<>();
		ISortedList<AcceptedItem> items = new SortedList<>();

		Session s = new Session("Security", 75);
		s.addAcceptedItem(new Paper("Alice; Bob", "First Talk"));
		s.addAcceptedItem(new Paper("Carol", "Second Talk"));
		sessions.add(s);

		ConferenceWriter.writeConferenceFile(out, "SIGCSE 2020", sessions, items);

		String text = "";
		Scanner sc = new Scanner(new File(path.toString()), "UTF-8");
		boolean firstLine = true;
		while (sc.hasNextLine()) {
			if (!firstLine) {
				text += "\n";
			}
			text += sc.nextLine();
			firstLine = false;
		}
		sc.close();

		assertTrue(text.startsWith("SIGCSE 2020"));
		assertTrue(text.contains("# Security,75"));
		assertTrue(text.contains("* Paper|Alice; Bob|First Talk"));
		assertTrue(text.contains("* Paper|Carol|Second Talk"));
		assertFalse(text.contains("# +++"));
	}

	/**
	 * Tests writing a conference file that has only unassigned accepted items and
	 * no session.
	 * 
	 * @throws Exception if an error occurs during file writing or reading
	 */
	@Test
	public void testUnassigned() throws Exception {
		Path path = Files.createTempFile("conf_out_unassigned_", ".txt");
		File out = new File(path.toString());

		ISortedList<Session> sessions = new SortedList<>();
		ISortedList<AcceptedItem> items = new SortedList<>();

		items.add(new Paper("Abe Leite; Saúl A. Blanco", "Effects of Human vs. Automatic Feedback"));
		items.add(new Paper("Kevin Lin", "Transitioning From Peer Instruction to POGIL"));

		ConferenceWriter.writeConferenceFile(out, "Wolf Proceedings 2026", sessions, items);

		String text = "";
		Scanner sc = new Scanner(new File(path.toString()), "UTF-8");
		boolean firstLine = true;
		while (sc.hasNextLine()) {
			if (!firstLine) {
				text += "\n";
			}
			text += sc.nextLine();
			firstLine = false;
		}
		sc.close();

		assertTrue(text.startsWith("Wolf Proceedings 2026"));
		assertTrue(text.contains("# +++"));
		assertTrue(text.contains("* Paper|Abe Leite; Saúl A. Blanco|Effects of Human vs. Automatic Feedback"));
		assertTrue(text.contains("* Paper|Kevin Lin|Transitioning From Peer Instruction to POGIL"));
	}

	/**
	 * Tests that an IAE is thrown when trying to write to a path that is a
	 * directory instead of a file.
	 * 
	 * @throws Exception if an error occurs while preparing the test directory
	 */
	@Test
	public void testIoError() throws Exception {
		Path path = Files.createTempDirectory("conf_writer_dir_");
		File dirAsFile = new File(path.toString());
		ISortedList<Session> sessions = new SortedList<>();
		ISortedList<AcceptedItem> items = new SortedList<>();

		try {
			ConferenceWriter.writeConferenceFile(dirAsFile, "Name", sessions, items);
			fail("Expected IllegalArgumentException");
		} catch (IllegalArgumentException e) {
			assertEquals("Unable to save file.", e.getMessage());
		}
	}
}
