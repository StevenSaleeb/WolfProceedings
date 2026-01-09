package edu.ncsu.csc216.wolf_proceedings.model.conference;

import java.io.File;

import edu.ncsu.csc216.wolf_proceedings.model.io.ConferenceWriter;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISortedList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SortedList;

/**
 * This class represent a conference that contains sessions and accepted items.
 * A conference has a name, a list of sessions, and a list of accepted items
 * that are not yet assigned to sessions, this class is responsible to add,
 * remove, edit and organize sessions and accepted items
 * 
 * @author Wali Viqas
 * @author Steven Saleeb
 */
public class Conference {

	/** Sorted list of sessions in this conference */
	private ISortedList<Session> sessions;

	/** Sorted list of accepted items not assigned to a session */
	private ISortedList<AcceptedItem> proceedings;

	/** The name of the conference */
	private String conferenceName;

	/** Tracks whether the conference has unsaved changes */
	private boolean isChanged;

	/**
	 * Constructs a new Conference with the given name
	 * 
	 * @param conferenceName the name of the conference
	 */
	public Conference(String conferenceName) {

		setConferenceName(conferenceName);
		sessions = new SortedList<Session>();
		proceedings = new SortedList<AcceptedItem>();
		this.isChanged = true;

	}

	/**
	 * Saves the conference to a file, and this includes the sessions and all
	 * accepted items in the correct format for loading later
	 * 
	 * @param conferenceFile the file to save the conference to
	 */
	public void saveConference(File conferenceFile) {
		ConferenceWriter.writeConferenceFile(conferenceFile, getConferenceName(), sessions, proceedings);
		setChanged(false);
	}

	/**
	 * Returns the name of the conference
	 * 
	 * @return the conference name
	 */
	public String getConferenceName() {
		return conferenceName;
	}

	/**
	 * Sets the name of the conference
	 * 
	 * @param conferenceName the name of the conference
	 * @throws IllegalArgumentException if the name is null or empty
	 */
	public void setConferenceName(String conferenceName) {
		if (conferenceName == null || conferenceName.isEmpty()) {
			throw new IllegalArgumentException("Invalid name.");
		}
		this.conferenceName = conferenceName;
	}

	/**
	 * Returns whether the conference has unsaved changes
	 * 
	 * @return true if the conference has been changed and false if it is not
	 */
	public boolean isChanged() {
		return isChanged;
	}

	/**
	 * Sets the changed status of the conference
	 * 
	 * @param changed true if the conference has changes and false if it is not
	 */
	public void setChanged(boolean changed) {
		this.isChanged = changed;
	}

	/**
	 * Adds a session to the conference
	 * 
	 * @param toAdd the session to add
	 * @return the index where the session was added
	 * @throws NullPointerException     if toAdd is null
	 * @throws IllegalArgumentException if the session can not be added or is a
	 *                                  duplicate
	 */
	public int addSession(Session toAdd) {
		if (toAdd == null) {
			throw new NullPointerException("Invalid session.");
		}

		try {
			sessions.add(toAdd);
			isChanged = true;
			return sessions.indexOf(toAdd);

		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Invalid session.");
		}
	}

	/**
	 * Edits a session at a given index
	 * 
	 * @param idx    the index of the session to edit
	 * @param toEdit the updated session
	 * @return the index where the updated session is now located
	 * @throws IllegalArgumentException  if the new session equals the old one or if
	 *                                   toEdit is invalid
	 * @throws NullPointerException      if toEdit is null
	 * @throws IndexOutOfBoundsException if index is out of bounds
	 */
	public int editSession(int idx, Session toEdit) {
		if (sessions.contains(toEdit)) {
			throw new IllegalArgumentException("Invalid session.");
		}

		if (toEdit == null) {
			throw new NullPointerException("Invalid session.");
		}

		if (idx < 0 || idx >= sessions.size()) {
			throw new IndexOutOfBoundsException();
		}

		sessions.remove(idx);
		sessions.add(toEdit);

		setChanged(true);

		return sessions.indexOf(toEdit);

	}

	/**
	 * Removes the session at the given index
	 * 
	 * @param idx the index of the session to remove
	 */
	public void removeSession(int idx) {

		sessions.remove(idx);
		isChanged = true;
	}

	/**
	 * Returns the session at the given index
	 * 
	 * @param idx the index of the session to return
	 * @return the session at the specified index
	 */
	public Session getSession(int idx) {
		return sessions.get(idx);
	} 

	/**
	 * Adds an accepted item to the list of proceedings
	 * 
	 * @param toAdd the accepted item to add
	 * @throws NullPointerException     if toAdd is null
	 * @throws IllegalArgumentException if adding fails or duplicate exists
	 */
	public void addAcceptedItem(AcceptedItem toAdd) {
		if (toAdd == null) {
			throw new NullPointerException("Invalid accepted item.");
		} 
		try {
			proceedings.add(toAdd);
			isChanged = true;
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}
	}

	/**
	 * Edits an accepted item at the given index in the proceedings list
	 * 
	 * @param idx    the index of the item to edit
	 * @param toEdit the updated accepted item
	 * @throws IllegalArgumentException  if the updated item already exists or is
	 *                                   invalid
	 * @throws NullPointerException      if toEdit is null
	 * @throws IndexOutOfBoundsException if index is out of valid range
	 */
	public void editAcceptedItem(int idx, AcceptedItem toEdit) {
		if (idx < 0 || idx >= proceedings.size()) {
			throw new IndexOutOfBoundsException();
		}

		if (toEdit == null) {
			throw new NullPointerException("Invalid accepted item.");
		}
	
		if (proceedings.get(idx) == toEdit) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}

		String editedAuthors = toEdit.getAuthors();
		String editedTitle = toEdit.getTitle();

		for (int i = 0; i < proceedings.size(); i++) {
			String currentAuthors = proceedings.get(i).getAuthors();
			String currentTitle = proceedings.get(i).getTitle();

			if (i != idx && editedAuthors.compareToIgnoreCase(currentAuthors) == 0
					&& editedTitle.compareToIgnoreCase(currentTitle) == 0) {
				throw new IllegalArgumentException("Invalid session.");
			}
		}

		proceedings.remove(idx);
		proceedings.add(toEdit);
		setChanged(true);
	}

	/**
	 * Removes an accepted item at the given index from the proceedings list
	 * 
	 * @param idx the index of the item to remove
	 */
	public void removeAcceptedItem(int idx) {
		proceedings.remove(idx);
		isChanged = true;
	}

	/**
	 * Adds an accepted item to a session
	 * 
	 * @param sessionIdx the index of the session to add the item to
	 * @param itemIdx    the index of the item in the proceedings list to add
	 * @throws IllegalArgumentException if the item can not be added to the session
	 */
	public void addItemToSession(int sessionIdx, int itemIdx) {
		Session s = sessions.get(sessionIdx);
		AcceptedItem item = proceedings.get(itemIdx);
		try {
			s.addAcceptedItem(item);
			isChanged = true;
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Cannot add item.");
		}
	}

	/**
	 * Removes an accepted item from a session
	 * 
	 * @param sessionIdx the index of the session
	 * @param itemIdx    the index of the item in the session to remove
	 */
	public void removeItemFromSession(int sessionIdx, int itemIdx) {
		Session s = sessions.get(sessionIdx);
		s.removeAcceptedItem(itemIdx);
		isChanged = true;
	}

	/**
	 * Returns a 2D array of session data and each row represents a session with its
	 * name, duration, and remaining time
	 * 
	 * @return a 2D array representing sessions
	 */
	public String[][] getSessionsAsArray() {
		String[][] arr = new String[sessions.size()][3];
		for (int i = 0; i < sessions.size(); i++) {
			Session s = sessions.get(i);
			arr[i][0] = s.getName();
			arr[i][1] = String.valueOf(s.getDuration());
			arr[i][2] = String.valueOf(s.getRemainingCapacity());
		}
		return arr;
	}

	/**
	 * Returns a 2D array of accepted items in a specific session
	 * 
	 * @param idx the index of the session
	 * @return a 2D array representing accepted items in the session
	 */
	public String[][] getAcceptedItemsInSessionAsArray(int idx) {
		Session s = sessions.get(idx);
		String[][] arr = new String[s.getItemList().size()][4];
		for (int i = 0; i < s.getItemList().size(); i++) {
			AcceptedItem item = s.getItemList().get(i);
			arr[i][0] = item.getType();
			arr[i][1] = item.getAuthors();
			arr[i][2] = item.getTitle();
			arr[i][3] = String.valueOf(item.getDuration());
		}
		return arr;
	}

	/**
	 * Returns a 2D array of all accepted items not assigned to a session
	 * 
	 * @return a 2D array representing all unassigned accepted items
	 */
	public String[][] getAcceptedItemsAsArray() { 
		String[][] arr = new String[proceedings.size()][5];
		for (int i = 0; i < proceedings.size(); i++) {
			AcceptedItem item = proceedings.get(i);
			arr[i][0] = item.getType();
			arr[i][1] = item.getAuthors();
			arr[i][2] = item.getTitle();
			arr[i][3] = String.valueOf(item.getDuration());
			
			if(item.getSession() == null) {
				arr[i][4] = "";
			} else {
				arr[i][4] = item.getSession().getName();
			}
		}
		return arr;
	}
}
