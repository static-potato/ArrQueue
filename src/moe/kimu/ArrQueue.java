package moe.kimu;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * A first-in-first-out (FIFO) implementation of a Queue using an ArrayList.
 * @param <T> The type of the elements that populate the queue.
 */
public class ArrQueue<T> {
	private ArrayList<T> data;
	
	/**
	 * Creates an ArrQueue ordering items in their natural order.
	 */
	public ArrQueue() {
		this.data = new ArrayList<>();
	}
	
	/**
	 * Adds the specified element to the queue.
	 * @param value The element to insert
	 * @return true
	 */
	public boolean add(T value) {
		return this.data.add(value);
	}
	
	/**
	 * Processes the first element in the queue.
	 * @return null if the collection is empty.
	 */
	public T poll() {
		try {
			return this.data.removeFirst();	
		} catch (NoSuchElementException e) {
			return null;
		}
	}
	
	/**
	 * Returns the first element in the queue without processing it.
	 * @return null if the collection is empty.
	 */
	public T peek() {
		try {
			return this.data.getFirst();	
		} catch (NoSuchElementException e) {
			return null;
		}
	}
	
	/**
	 * Returns the number of elements in the queue.
	 * @return The number of elements in the collection.
	 */
	public int size() {
		return this.data.size();
	}
	
	/**
	 * Whether the collection is empty or not.
	 * @return true if there are no elements, false if its not empty.
	 */
	public boolean isEmpty() {
		return this.data.isEmpty();
	}
	
	/**
	 * Removes all the items in the queue.
	 */
	public void clear() {
		this.data.clear();
	}
	
	/**
	 * Returns a String representation of the queue and its elements.
	 * @return String representation of the queue.
	 */
	public String toString() {
		return this.data.toString();
	}
}
