package edu.ncsu.csc216.wolf_proceedings.model.io;

import java.io.File;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import edu.ncsu.csc216.wolf_proceedings.model.conference.Conference;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.LightningTalk;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Panel;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;

/**
 * This class is responsible to read conference data from a file and to converts
 * it into a conference object and this includes creating sessions and accepted
 * items from the file contents.
 * 
 * @author Steven Saleeb
 * @author Wali Viqas
 */
public class ConferenceReader {
	
	/**
	 * Constructs a ConferenceReader for reading conference data
	 */
	public ConferenceReader() {
	    // empty for the sake of Javadoc warning
	}

	/**
	 * Reads a conference from a file and returns a conference object and the file
	 * should contain all sessions and accepted items in the correct format
	 * 
	 * @param conferenceFile the file containing conference data
	 * @return a Conference object containing sessions and accepted items
	 * @throws IllegalArgumentException if the file is invalid
	 */
	public static Conference readConferenceFile(File conferenceFile) {
		if (conferenceFile == null) {
			throw new IllegalArgumentException("Unable to load file.");
		}

		
		try {
			Scanner in = new Scanner(new FileInputStream(conferenceFile));
			String fileText = "";
			while (in.hasNextLine()) {
				fileText += in.nextLine();
				fileText += "\n";
			}
			in.close();
		

		Scanner top = new Scanner(fileText);
		String confName = top.nextLine().trim();
		Conference conf = new Conference(confName);

		top.useDelimiter("\\r?\\n?[#]");
		while (top.hasNext()) {

			try {
				Session session = processSession(conf, top.next());
				if (session != null) {
					conf.addSession(session);
				}
			}
			catch (IllegalArgumentException e) {
				// skip
			}
		
		}
		top.close();
		conf.setChanged(false);
		return conf;
	}
	catch (FileNotFoundException e) {
		throw new IllegalArgumentException("Unable to load file.");
	}
		
		
	}

	/**
	 * Processes a single session's text data and converts it into a session object
	 * and the session is associated with the given conference
	 * 
	 * @param conference  the conference that the session belongs to
	 * @param sessionText the text representing a session from the file
	 * @return a session object created from the text
	 * @throws IllegalArgumentException if the session is invalid 
	 */
	private static Session processSession(Conference conference, String sessionText) {
		Scanner block = new Scanner(sessionText);
		String header;
		try {
			header = block.nextLine().trim();
		} catch (NoSuchElementException e) {
			block.close();
			throw new IllegalArgumentException();
		}

		if ("+++".equals(header)) {

			block.useDelimiter("\\r?\\n?[*]");
			while (block.hasNext()) {
				String itemTok = block.next();

				itemTok = itemTok.trim();
				if (itemTok.isEmpty()) {
					continue;
				}
				try {
					AcceptedItem it = processAcceptedItem(itemTok);
					conference.addAcceptedItem(it);
				} catch (IllegalArgumentException e) {
					// skip
				}
			}
			block.close();
			return null;
		}

		String name; 
		int duration;
		try {
			Scanner h = new Scanner(header);
			h.useDelimiter(",");

			if (!h.hasNext()) {
				h.close();
				block.close();
				throw new IllegalArgumentException();
			}
			name = h.next();

			if (name.isEmpty()) {
				h.close();
				block.close();
				throw new IllegalArgumentException();
			}

			if (!h.hasNextInt()) {
				h.close();
				block.close();
				throw new IllegalArgumentException();
			}
			duration = h.nextInt();
			h.close();
		} catch (Exception e) { 
			block.close();
			throw new IllegalArgumentException();
		}

		Session s = new Session(name, duration);

		block.useDelimiter("\\r?\\n?[*]");

		while (block.hasNext()) {
			String itemTok = block.next();

			itemTok = itemTok.trim();
			if (itemTok.isEmpty()) {
				continue;
			}
			try {
				AcceptedItem it = processAcceptedItem(itemTok);
				s.addAcceptedItem(it);
				conference.addAcceptedItem(it);
			} catch (IllegalArgumentException e) { 
				// skip
			}
		}

		block.close();
		return s;
		
		
    
	}

	/**
	 * Processes a single accepted item's text data and converts it into an
	 * acceptedItem object
	 * 
	 * @param acceptedItemText the text representing an accepted item from the file
	 * @return an acceptedItem object created from the text
	 * @throws IllegalArgumentException if the item is formatted incorrectly
	 */
	private static AcceptedItem processAcceptedItem(String acceptedItemText) {
		String line = acceptedItemText.startsWith("*") ? acceptedItemText.substring(1) : acceptedItemText;
		line = line.trim();

		Scanner scan = new Scanner(line);
		scan.useDelimiter("\\|");

		try {
			String type = scan.next().trim();
			String authors = scan.next().trim();
			String title = scan.next().trim();

			if ("Paper".equals(type)) {
				AcceptedItem out;
				if (scan.hasNextInt()) {
					int d = scan.nextInt();
					if (scan.hasNext()) {
						scan.close();
						throw new IllegalArgumentException();
					}
					out = new Paper(authors, title, d);
				} else {
					if (scan.hasNext()) {
						scan.close();
						throw new IllegalArgumentException();
					}
					out = new Paper(authors, title);
				}
				scan.close();
				return out;
			}

			if ("Panel".equals(type)) {
				if (scan.hasNext()) {
					scan.close();
					throw new IllegalArgumentException();
				}
				scan.close();
				return new Panel(authors, title);
			}

			if ("LightningTalk".equals(type)) {
				if (scan.hasNext()) {
					scan.close(); 
					throw new IllegalArgumentException();
				}
				scan.close();
				return new LightningTalk(authors, title);
			}

			scan.close();
			throw new IllegalArgumentException();

		} catch (NoSuchElementException e) {
			scan.close();
			throw new IllegalArgumentException();
		}
		
	}
}
