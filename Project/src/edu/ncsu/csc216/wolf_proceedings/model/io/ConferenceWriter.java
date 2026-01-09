package edu.ncsu.csc216.wolf_proceedings.model.io;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;


import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISortedList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SortedList;


/**
 * This class is responsible to write the data of a Conference to a file in the proper format and 
 * this includes the conference name, all sessions, and all accepted items
 * @author Wali Viqas
 * @author Steven Saleeb
 */
public class ConferenceWriter { 
	
	/**
	 * Constructs a ConferenceWriter for writing conference data.
	 */
	public ConferenceWriter() {
	    // empty for sake of Javadoc warning
	}
	
	/**
     * Writes the conference information to the given file and 
     * the file will contain the conference name followed by sessions and accepted items in the correct format.
     * @param conferenceFile the file to write the conference data to
     * @param conferenceName the name of the conference
     * @param session a list of sessions in the conference
     * @param proceedings a list of accepted items not assigned to a session
     * @throws IllegalArgumentException if the file cannot be written to
     */
	public static void writeConferenceFile(File conferenceFile, String conferenceName, ISortedList<Session> session,
			ISortedList<AcceptedItem> proceedings) {
		
		PrintStream out;
        try {
            out = new PrintStream(conferenceFile);
            out.println(conferenceName);

            ISortedList<AcceptedItem> printed = new SortedList<>(); 
            for (int i = 0; i < session.size(); i++) {
                Session s = session.get(i);
                out.println("# " + s.getName() + "," + s.getDuration());
                for (int j = 0; j < s.getItemList().size(); j++) {
                    AcceptedItem item = s.getItemList().get(j);
                    out.println("* " + item);
                    printed.add(item);
                }
            }  
  
            boolean unassignedHeader = false;
            for (int k = 0; k < proceedings.size(); k++) {
                AcceptedItem item = proceedings.get(k);
                if (!printed.contains(item)) {
                    if (!unassignedHeader) { out.println("# +++"); unassignedHeader = true; }
                    out.println("* " + item);
                }
            }

            out.close();

        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to save file.");
        }
	}
}
