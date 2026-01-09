package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

/**
 * This class represents a Paper which is a type of presentation at a conference
 * and papers have a default duration of 15 minutes.
 * 
 * @author Wali Viqas
 * @author Steven Saleeb
 */
public class Paper extends AcceptedItem {

	/** Default duration for a paper in minutes */
	private static final int DEFAULT_PAPER_DURATION = 15;

	/** The type of the accepted item */
	private static final String ITEM_TYPE = "Paper";

	/**
	 * Constructs a Paper with the given authors and title
	 * 
	 * @param authors the authors of the paper
	 * @param title   the title of the paper
	 */
	public Paper(String authors, String title) {
		super(ITEM_TYPE, authors, title, DEFAULT_PAPER_DURATION);
	}

	/**
	 * Constructs a Paper with the given authors, title, and custom duration
	 * 
	 * @param authors  the authors of the paper
	 * @param title    the title of the paper
	 * @param duration the presentation duration of the paper in minutes
	 */
	public Paper(String authors, String title, int duration) {
		super(ITEM_TYPE, authors, title, duration);
	}

	/**
	 * Returns a string representation of the paper and this should include the
	 * type, title, authors, and duration
	 * 
	 * @return string representation of the Paper
	 */
	@Override
	public String toString() {
		return super.toString();
	}
}
