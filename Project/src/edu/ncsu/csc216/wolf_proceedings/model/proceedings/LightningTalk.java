package edu.ncsu.csc216.wolf_proceedings.model.proceedings;


/**
 * This class represents a Lightning Talk which is a short presentation at a conference and lighting talks always 
 * have a fixed duration of 5 minutes
 * @author Wali Viqas 
 * @author Steven Saleeb
 */
public class LightningTalk extends AcceptedItem {
	
	/** The fixed duration of a Lightning Talk in minutes */
	private static final int PRESENTATION_LENGTH = 5;
	
	/** The type of this accepted item */
	private static final String ITEM_TYPE = "LightningTalk";
	
	/**
     * Constructs a Lightning Talk with the given authors and title and the type is automatically set to LightningTalk and duration to 5 minutes
     * @param authors the authors of the Lightning Talk
     * @param title the title of the Lightning Talk
     */
	public LightningTalk(String authors, String title) {
		super(ITEM_TYPE, authors, title, PRESENTATION_LENGTH);
	}
}
