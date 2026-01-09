package edu.ncsu.csc216.wolf_proceedings.model.proceedings;



/**
 * This class represents a Panel which is a type of presentation at a conference and 
 * panels always have a fixed duration of 75 minutes.
 * @author Steven Saleeb
 * @author Wali Viqas
 */
public class Panel extends AcceptedItem {
	
	/** The fixed duration of a Panel in minutes */
	private static final int PRESENTATION_LENGTH = 75;
	
	/** The type of this accepted item */
	private static final String ITEM_TYPE = "Panel";
	
	/**
     * Constructs a panel with the given authors and title and the type is automatically set to Panel and duration to 75 minutes
     * @param authors the authors of the Panel
     * @param title the title of the Panel
     */
	public Panel(String authors, String title) {
		super(ITEM_TYPE, authors, title, PRESENTATION_LENGTH);
		
	} 
}
