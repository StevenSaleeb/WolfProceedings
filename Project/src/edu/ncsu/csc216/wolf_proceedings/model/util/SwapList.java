package edu.ncsu.csc216.wolf_proceedings.model.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class represent a list that allows swapping and moving elements and 
 * this list is responsible to use an array to store elements and automatically when it reaches full capacity
 * @author Steven Saleeb 
 * @author Wali Viqas
 * @param <E> type for the SwapList
 */
public class SwapList<E> implements ISwapList<E> {
	
	/** Array of elements */
    private E[] list;

    /** Current number of elements */
    private int size;

    /** The starting capacity of the list */
    private static final int INITIAL_CAPACITY = 10;

   /**
    * Constructs an empty SwapList
    */
    public SwapList() {
    	@SuppressWarnings("unchecked")
        E[] arr = (E[]) new Object[INITIAL_CAPACITY];
        list = arr;
        size = 0;
    }
 
    /**
     * Adds a new element to the end of the list and 
     * if the list is full it increases the capacity before adding
     * @param element the element to add
     * @throws NullPointerException if element is null
     */
    @Override
    public void add(E element) {
       if (element == null) {
    	   throw new NullPointerException("Cannot add null element.");
       } 
       checkCapacity(size + 1);
       list[size] = element;
       size++;
    }

    /**
     * Checks and expands the capacity of the list if needed and 
     * creates a new larger array and copies elements into it
     * @param newSize the required new size
     */
    @SuppressWarnings("unchecked")
    private void checkCapacity(int newSize) {
    	int currLength = (list == null) ? 0 : list.length;
        if (newSize <= currLength) return;

        int base = (currLength == 0) ? INITIAL_CAPACITY : currLength * 2;
        int newCap = Math.max(base, newSize);

        E[] bigger = (E[]) new Object[newCap];
        for (int i = 0; i < size; i++) {
            bigger[i] = list[i];
        }
        list = bigger; // point list to the new bigger array
    }

    /**
     * Removes and returns the element at the given index and 
     * shifts all elements after it one position to the left
     * @param idx the index of the element to remove
     * @return the removed element
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public E remove(int idx) {
    	checkIndex(idx);
        
        E removedIdx = list[idx];
        
        for (int i = idx; i < size - 1; i++) {
        	list[i] = list[i + 1];
        }
        
        // reduce size counter and nullify the last spot 
        size--;
        list[size] = null;
        
        return removedIdx;
    }

    /**
     * Validates that the given index is within the list’s range 
     * @param idx the index to check
     * @throws IndexOutOfBoundsException if the given index is out of bounds
     */
    private void checkIndex(int idx) {
    	if (idx < 0 || idx > size - 1) {
    		throw new IndexOutOfBoundsException("Invalid index.");
    	}
    }

    /**
     * Moves the element at the given index one position up and 
     * does nothing if the element is already at the top
     * @param idx the index of the element to move
     * @throws IndexOutOfBoundsException if the given index is out of bounds
     */
    @Override
    public void moveUp(int idx) {
    	checkIndex(idx);
    	
    	if (idx == 0) {
    		return; // do nothing since already at top
    	}
    	
    	E temp = list[idx];
    	list[idx] = list[idx - 1];
    	list[idx - 1] = temp;
    }

    /**
     * Moves the element at the given index one position down and
     * does nothing if the element is already at the bottom
     * @param idx the index of the element to move
     * @throws IndexOutOfBoundsException if the given index is out of bounds
     */
    @Override
    public void moveDown(int idx) {
    	checkIndex(idx);
    	
    	if (idx == size - 1) {
    		return; // already at bottom 
    	}
    	
    	E temp = list[idx];
    	list[idx] = list[idx + 1];
    	list[idx + 1] = temp;
    }

    /**
     * Moves the element at the given index to the front of the list and
     * shifts other elements back one position. If it is already at the front,
     * nothing changes.
     * @param idx the index of the element to move
     * @throws IndexOutOfBoundsException if the given index is out of bounds
     */
    @Override
    public void moveToFront(int idx) {
    	checkIndex(idx);
    	
    	if (idx == 0) {
    		return; // alredy at front
    	}
    	
    	E temp = list[idx];
    	
    	for (int i = idx; i > 0; i--) {
        	list[i] = list[i - 1];
        }
    	
    	list[0] = temp;
    	
    }

    /**
     * Moves the element at the given index to the end of the list and
     * shifts other elements forward one position
     * @param idx the index of the element to move
     * @throws IndexOutOfBoundsException if the given index is out of bounds
     */
    @Override
    public void moveToBack(int idx) {
    	checkIndex(idx);
    	
    	if (idx == size - 1) {
    		return; // already at back
    	}
    	
    	E temp = list[idx];
    	
    	for (int i = idx; i < size - 1; i++) {
    		list[i] = list[i + 1];
    	}
    	
    	list[size - 1] = temp;
    }

    /**
     * Returns the element at the given index
     * @param idx the index of the element to get
     * @return the element at that position
     * @throws IndexOutOfBoundsException if the given index is out of bounds
     */
    @Override
    public E get(int idx) {
    	checkIndex(idx);
    	
        E targetIdx = list[idx];
        return targetIdx;
    }

    /**
     * Returns the number of elements currently in the list
     * @return the list size
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns an iterator that goes through all elements in the list
     * in order from first to last
     * @return an iterator for this list
     */
    public Iterator<E> iterator() {
        return new SwapListIterator();
    }

    /**
     * This class allows going through the elements of the list one by one using an iterator pattern
     * @author Steven Saleeb
     * @author Wali Viqas
     */
    private class SwapListIterator implements Iterator<E> {

    	/** Current position of the iterator */
        private int current = 0; 
        
        /** Index of the last returned element */
        private int lastReturnedIndex = -1;

        /**
         * Creates a new iterator starting at the beginning of the list
         */
        public SwapListIterator() {
        
        }

        /**
         * Returns true if there are more elements to visit
         * @return true if another element exists and false if it is not
         */
        @Override
        public boolean hasNext() {
            return current < size;
        }
        
        

        /**
         * Returns the next element in the list and moves the iterator forward
         * @return the next element
         */
        @Override
        public E next() {
            if (!hasNext()) {
            	throw new NoSuchElementException();
            }
            
            lastReturnedIndex = current;   
            return list[current++];

        }

        /**
         * Removes the last element 
         */
        @Override
        public void remove() {
        	if (lastReturnedIndex == -1) {
                throw new IllegalStateException(); 
            }
        	
            SwapList.this.remove(lastReturnedIndex);
            
            current = lastReturnedIndex;

            lastReturnedIndex = -1;
        }
    }
	
}
