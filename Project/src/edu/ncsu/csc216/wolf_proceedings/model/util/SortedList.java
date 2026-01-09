package edu.ncsu.csc216.wolf_proceedings.model.util;

/**
 * This class is a LinkedList that stores elements in sorted order and it makes sure that 
 * each element is added in the correct position
 * @author Wali Viqas
 * @author Steven Saleeb
 * @param <E> type for SortedList
 */
public class SortedList<E extends Comparable<E>> implements ISortedList<E> {
	
	/** The number of elements in the list */
	private int size;
	
	/** First node in the list */
	private ListNode head;

	
	/**
	 * Construct an empty sorted list
	 */
	public SortedList() {
		size = 0;
	}
	
	/**
	 * Adds a new element to the list in sorted order and 
	 * the list remains sorted after the new element is added
	 * @param element the element to add
	 * @throws NullPointerException if element is null
	 * @throws IllegalArgumentException if element cannot be added 
	 */
	@Override
	public void add(E element) {
		if (element == null) {
			throw new NullPointerException("Cannot add null element.");
		}
		
		if (head == null || element.compareTo(head.data) < 0) {
			head = new ListNode(element, head); 
		    size++; 
		    return;
		}
		
		ListNode prev = null;
	    ListNode curr = head;
	    
	    while (curr != null) {
	        int compare = element.compareTo(curr.data);

	        if (compare == 0) {
	            throw new IllegalArgumentException("Cannot add duplicate element.");
	        } else if (compare < 0) {
	            ListNode node = new ListNode(element, curr);
	            if (prev == null) {          
	                head = node;
	            } else {                      
	                prev.next = node;
	            }
	            size++;
	            return;
	        }

	        prev = curr;
	        curr = curr.next;
	    }

	    prev.next = new ListNode(element, null);
	    size++;
	}
	
	/**
	 * Removes and returns the element at the given index
	 * @param idx the index of the element to remove
	 * @return the removed element
	 * @throws IndexOutOfBoundsException if the idx is out of bounds
	 * 		for the list
	 */
	@Override
	public E remove(int idx) {
		checkIndex(idx);
		
		if (idx == 0) {
			E value = head.data;
			head = head.next; // get the value right after first node
			size--;
			return value;
		}
		
		ListNode prev = head;
		for (int i = 0; i < idx - 1; i++) {
			prev = prev.next;
		}
		
		ListNode target = prev.next;
		E value = target.data;
		prev.next = target.next;
		
		size--;
		return value;
	}
	
	/**
	 * Checks that the given index is valid for the current list size
	 * @param idx the index to check
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	private void checkIndex(int idx) {
		if (idx < 0 || idx >= size) {
	        throw new IndexOutOfBoundsException("Invalid index.");
	    }
	}
	
	/**
	 * Checks whether the list contains the given element
	 * @param element the element to search for
	 * @return true if the element is found 
	 */
	@Override
	public boolean contains(E element) {
		if (element == null) {
			return false; 
		}

	    ListNode curr = head;
	    while (curr != null) {
	        int cmp = element.compareTo(curr.data);
	        if (cmp == 0) {
	        	return true;    
	        }
	        if (cmp < 0) {
	        	return false;    
	        }
	        curr = curr.next;              
	    }
	    
	    return false;
	}
	
	/**
	 * Returns the element at the given index
	 * @param idx the index of the element
	 * @return the element at that index
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	@Override
	public E get(int idx) {
		checkIndex(idx);
		
		ListNode curr = head; 
		for (int i = 0; i < idx; i++) {
			curr = curr.next;
		}
		
		return curr.data;
	}
	
	/**
	 * Returns the number of elements in the list
	 * @return the current size of the list
	 */
	@Override
	public int size() {
		return size;
	}
	
	/**
	 * Returns the index of the given element in the list
	 * @param element the element to find
	 */
	@Override
	public int indexOf(E element) {
		if (element == null) {
			return -1;  
		}

	    int idx = 0;
	    ListNode curr = head;

	    while (curr != null) {
	        int compare = element.compareTo(curr.data);

	        if (compare == 0) {
	        	return idx;    
	        }
	        if (compare < 0) {
	        	return -1;      
	        }

	        curr = curr.next;
	        idx++;
	    }
	    return -1; 
	}
	
	/**
	 * This class represents a single node in the linked list and
	 * each node stores data and a reference to the next node
	 * @author Wali Viqas
	 * @author Steven Saleeb
	 */
	public class ListNode {
		
		/** The data stored in this node */
		private E data;
		
		/** The next node in the list */
        private ListNode next;

        /**
         * Creates a new node with the given data and link to the next node
         * @param data the data stored in this node
         * @param next the next node in the list
         */
        public ListNode(E data, ListNode next) {
            this.data = data;
            this.next = next;
        }
	}

}
