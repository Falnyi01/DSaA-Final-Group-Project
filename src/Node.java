/**
 * Represents a node in a doubly linked list.
 * Stores data and references to the next and previous nodes.
 * The count represents how many times equal data has been inserted.
 *
 * @param <T> the type of data stored in the node
 */
public class Node<T extends Comparable<? super T>> implements Comparable<Node<T>> {

    private T data;
    private int count;
    private Node<T> next;
    private Node<T> previous;

    /**
     * Initializes an empty node.
     */
    public Node() {
        this(null);
        count = 0;
    }

    /**
     * Initializes a node with the specified data.
     *
     * @param data the data to store
     */
    public Node(T data) {
        this.data = data;
        next = null;
        previous = null;
        
        if (data != null) 
            count = 1;
    }

    /**
     * Returns the data stored in this node.
     *
     * @return the stored data
     */
    public T getData() {
        return data;
    }

    /**
     * Sets the data stored in this node.
     *
     * @param data the new data
     */
    public void setData(T data) {
        this.data = data;
    }

    /**
     * Returns how many times this node's data occurs.
     *
     * @return the count
     */
    public int getCount() {
        return count;
    }

    /**
     * Sets the occurrence count for this node's data.
     *
     * @param count the new occurrence count
     */
    public void setCount(int count) {
        this.count = count;
    }

    /**
     * Adds the specified amount to the count of this data.
     *
     * @param amount the amount to add
     */
    public void addCount(int amount) {
        count += amount;
    }

    /**
     * Returns the next node.
     *
     * @return the next node, or null if none exists
     */
    public Node<T> getNext() {
        return next;
    }

    /**
     * Sets the next node.
     *
     * @param next the node to link to
     */
    public void setNext(Node<T> next) {
        this.next = next;
    }

    /**
     * Returns the previous node.
     *
     * @return the previous node, or null if none exists
     */
    public Node<T> getPrevious() {
        return previous;
    }

    /**
     * Sets the previous node.
     *
     * @param previous the node to link to
     */
    public void setPrevious(Node<T> previous) {
        this.previous = previous;
    }

    /**
     * Compares this node's data with another node's data.
     *
     * @param other the node to compare with
     * @return a negative number, zero, or a positive number
     */
    @Override
    public int compareTo(Node<T> other) {
        return data.compareTo(other.data);
    }
}
