package edu.ncsu.csc216.wolf_proceedings.model.session;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISwapList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SwapList;

/**
 * This class represents a session at a conference and the session has a name, a
 * duration, and a list of AcceptedItems. Sessions can add or remove accepted
 * items and track the remaining time available.
 * 
 * @author Steven Saleeb
 * @author Wali Viqas
 */
public class Session implements Comparable<Session> {

	/** Name of the session */
	private String name;

	/** Duration of the session in minutes */
	private int duration;

	/** Minimum allowed duration for a session */
	private static final int MIN_DURATION = 5;

	/** Maximum allowed duration for a session */
	private static final int MAX_DURATION = 120;

	/** List of accepted items in this session */
	private ISwapList<AcceptedItem> items;

	/**
	 * Constructs a session with the given name and duration and initializes an
	 * empty list of accepted items
	 * 
	 * @param name     the name of the session
	 * @param duration the duration of the session in minutes
	 */
	public Session(String name, int duration) {

		setName(name);
		setDuration(duration);
		items = new SwapList<AcceptedItem>();

	}

	/**
	 * Returns the name of the session
	 * 
	 * @return the session name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name of the session
	 * 
	 * @param name the new session name
	 */
	public void setName(String name) {
		if (name == null || name.isEmpty()) {
			throw new IllegalArgumentException("Invalid session.");
		}

		this.name = name;

	}

	/**
	 * Returns the duration of the session in minutes
	 * 
	 * @return the session duration
	 */
	public int getDuration() {
		return duration;
	}

	/**
	 * Sets the duration of the session in minutes
	 * 
	 * @param duration the new session duration
	 */
	public void setDuration(int duration) {
		if (duration < MIN_DURATION || duration > MAX_DURATION) {
			throw new IllegalArgumentException("Invalid session.");
		}
		this.duration = duration;
	}

	/**
	 * Returns the list of accepted items in this session
	 * 
	 * @return the list of items
	 */
	public ISwapList<AcceptedItem> getItemList() {
		return items;
	}

	/**
	 * Adds an accepted item to this session
	 * 
	 * @param item the accepted item to add
	 * @throws IllegalArgumentException if the item is null, does not fit in the
	 *                                  remaining capacity, or is already assigned
	 *                                  to a different session
	 */
	public void addAcceptedItem(AcceptedItem item) {
		if (item == null) {
			throw new IllegalArgumentException("Cannot add item.");
		}

		if (item.getSession() != null && item.getSession() != this) {
			throw new IllegalArgumentException("Cannot add item.");
		}

		for (int i = 0; i < items.size(); i++) {
			if (items.get(i) == item) {
				throw new IllegalArgumentException("Cannot add item."); 
			}
		}

		if (item.getDuration() > getRemainingCapacity()) { 
			throw new IllegalArgumentException("Cannot add item."); 
		}

		items.add(item);
		item.setSession(this);
	}

	/**
	 * Removes an accepted item from this session by its index
	 * 
	 * @param idx the index of the item to remove
	 * @throws IndexOutOfBoundsException if the index is out of range
	 */
	public void removeAcceptedItem(int idx) {
		AcceptedItem removed = items.remove(idx);

		if (removed != null && removed.getSession() == this) {
			removed.setSession(null);
		}
	}

	/**
	 * Returns the remaining available time in the session
	 * 
	 * @return remaining duration in minutes
	 */
	public int getRemainingCapacity() {
		int used = 0;
		for (int i = 0; i < items.size(); i++) {
			used += items.get(i).getDuration();
		}
		return duration - used;
	}

	/**
	 * Compares this session to another session and the comparison is typically
	 * based on the session name
	 * 
	 * @param other the other session to compare to
	 * @return 0
	 */
	public int compareTo(Session other) {
		return this.name.compareTo(other.name);
	}

	/**
	 * Returns a string representation of the session and this should include the
	 * session name and possibly its duration.
	 * 
	 * @return string representation of the session
	 */
	public String toString() {
		String base = "# " + getName() + "," + getDuration() + "\n";
		for (AcceptedItem item : items) {
			base += item.toString() + "\n";
		}

		return base;
	}
}
