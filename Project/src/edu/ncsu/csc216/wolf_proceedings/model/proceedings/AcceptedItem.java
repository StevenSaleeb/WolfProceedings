package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import edu.ncsu.csc216.wolf_proceedings.model.session.Session;


/**
 * This class represents an item that has been accepted to a conference, such as a paper, panel, or lightning talk and
 * each accepted item has a type, authors, title, duration, and may belong to a session.
 * @author Steven Saleeb
 * @author Wali Viqas
 */
public abstract class AcceptedItem implements Comparable<AcceptedItem> {
	
	/** The names of the authors of the item */
	private String authors;
	
	/** The title of the item */
	private String title;
	
	/** The type of the item */
	private String type;
	
	/** The presentation duration of the item in minutes */
	private int duration;
	
	/** The session this item is assigned to */
	private Session session;
	
	/** The minimum allowed duration for an accepted item */
	public static final int MIN_DURATION = 5;
	
	/** The maximum allowed duration for an accepted item */
	public static final int MAX_DURATION = 120;
	
	
	/**
     * Constructs an AcceptedItem with the given type, authors, title, and duration and 
     * the item is initially not assigned to any session
     * @param type the type of the accepted item
     * @param authors the authors of the item
     * @param title the title of the item
     * @param duration the duration of the item in minutes
     * @throws IllegalArgumentException if type, authors, or title are null or empty,
 *                                  or if duration is less than MIN_DURATION
 *                                  or greater than MAX_DURATION
     */
	public AcceptedItem(String type, String authors, String title, int duration) {
		if (type == null || type.isEmpty() || authors == null || authors.isEmpty() || title == null
				|| title.isEmpty() || duration < MIN_DURATION || duration > MAX_DURATION) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}
		
		session = null;
		
		this.type = type;
		this.authors = authors;
		this.title = title;
		this.duration = duration;
	}
				
		
	/** 
     * Returns the authors of this accepted item
     * @return authors the authors of the item
     */
	public String getAuthors() {
		return authors;
	}
	
	/**
     * Sets the authors of this accepted item
     * @param authors the authors to set
     * @throws IllegalArgumentException if authors is null or empty
     */
	public void setAuthors(String authors) {
		if (authors == null || authors.isEmpty()) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}
		
		this.authors = authors;
	}
	
	/** 
     * Returns the title of this accepted item
     * @return the title 
     */
	public String getTitle() {
		return title;
	}
	
	/**
     * Sets the title of this accepted item
     * @param title the title to set
     * @throws IllegalArgumentException if title is null or empty
     */
	public void setTitle(String title) {
		if (title == null || title.isEmpty()) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}
		
		this.title = title;
	}
	
	/** 
     * Returns the type of this accepted item
     * @return the type
     */
	public String getType() {
		return type;
	}
	
	/**
     * Sets the type of this accepted item
     * @param type the type to set
     * @throws IllegalArgumentException if type is null or empty
     */
	public void setType(String type) {
		if (type == null || type.isEmpty()) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}
		
		this.type = type;
	}
	
	/**
     * Returns the duration of this accepted item in minutes.
     * @return the duration
     */
	public int getDuration() {
		return duration;
	}
	
	/**
     * Sets the duration of this accepted item
     * @param duration the duration to set
     * @throws IllegalArgumentException if the duration is less than MIN_DURATION
     * 									or greater than MAX_DURATION
     */
	public void setDuration(int duration) {
		if (duration < MIN_DURATION || duration > MAX_DURATION) {
			throw new IllegalArgumentException("Invalid accepted item.");
		}
		
		this.duration = duration;
	}
	
	/**
     * Assigns the accepted item to a session
     * @param session the session to assign this item to
     */
	public void addSession(Session session) {
	    if (session == null) {
	        throw new IllegalArgumentException("Cannot add item.");
	    }
	    
	    if (this.session != null) {
	        throw new IllegalArgumentException("Cannot add item.");
	    }
	    
	    try {
	        session.addAcceptedItem(this);
	        this.session = session;
	        
	    } catch (IllegalArgumentException e) {
 	        throw new IllegalArgumentException("Cannot add item.");
	    }
	}
	
	/**
     * Removes the accepted item from its assigned session
     */
	public void removeSession() {
		this.session = null;
	}
	
	/**
     * Returns the session this accepted item is assigned to
     * @return the session or null if not assigned
     */
	public Session getSession() {
		return session;
	}
	
	/**
     * Sets the session this accepted item is assigned to
     * @param session the session to set, or null if unassigned
     */
    public void setSession(Session session) {
        this.session = session;
    }
	
	/**
     * Compares this accepted item to another accepted item alphabetically by authors and
     * then by title if authors are the same
     * @param other the other accepted item to compare to
     * @return a negative integer if this item comes before the other items,
     * 			zero if they are equal based on authors and title,
     * 			or a positive integer if this item comes after the other item
     * @throws NullPointerException if other accepted item is null
     */
	@Override
	public int compareTo(AcceptedItem other) {
		if (other == null) {
			throw new NullPointerException(); 
		}
	    int byAuthors = this.authors.compareToIgnoreCase(other.authors);
	    if (byAuthors != 0) {
	    	return byAuthors;
	    }
	    return this.title.compareToIgnoreCase(other.title);
	}
	
	/**
     * Returns a string representation of this accepted item including type, authors, title, and duration
     * @return string representing this accepted item
     */
	@Override
	public String toString() {
		String base = getType() + "|" + getAuthors() + "|" + getTitle();

	    if ("Paper".equals(getType()) && getDuration() != 15) {
	        return base + "|" + getDuration();
	    } 
	    if ("LightningTalk".equals(getType()) && getDuration() != 5) {
	        return base + "|" + getDuration();
	    }
	    if ("Panel".equals(getType()) && getDuration() != 75) {
	        return base + "|" + getDuration();
	    }

	    return base;
	}
}
