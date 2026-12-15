import java.util.function.Consumer;

/**
 * Stores comparable values in a sorted doubly linked list.
 * Equal values share a node whose count tracks the number of occurrences.
 *
 * @param <T> the type of values stored in the list
 */
public class LinkedList<T extends Comparable<? super T>> {

    // Track the ends and the number of distinct values in the list.
    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Creates an empty linked list.
     */
    public LinkedList() {

        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Creates a linked list with one element.
     *
     * @param data the element to store in the list
     */
    public LinkedList(T data) {

        // Call default constructor
        this();

        if (data == null) {
            return;
        }

        // Set head and tail to data node
        Node<T> newNode = new Node<>(data);
        head = newNode;
        tail = newNode;

        size++;
    }

    /**
     * Gets the head node in the list.
     *
     * @return the head node, or null if the list is empty
     */
    public Node<T> getHead() {
        return head;
    }

    /**
     * Gets the tail node in the list.
     *
     * @return the tail node, or null if the list is empty
     */
    public Node<T> getTail() {
        return tail;
    }

    /**
     * Adds an element in sorted order.
     * Does nothing if the given element is null.
     *
     * @param data the element to add
     */
    public void insert(T data) {
        insertSorted(data);
    }


    /**
     * Inserts an element in sorted order.
     *
     * @param data the element to add
     */
    private void insertSorted(T data) {

        // Prevents inserting null
        if (data == null) {
            return;
        }

        Node<T> newNode = new Node<>(data);

        // If the list is empty, set head and tail to new node
        if (head == null) {
            head = newNode;
            tail = newNode;
        } 
        
        // If new node is equal to head, increase its count
        else if (newNode.compareTo(head) == 0) {
            head.addCount(1);
            return;
        }

        // If new node is less than head, insert at the beginning
        else if (newNode.compareTo(head) < 0) {
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        }

        // If new node is equal to tail, increase its count
        else if (newNode.compareTo(tail) == 0) {
            tail.addCount(1);
            return;
        }

        // If new node is greater than tail, insert at the end
        else if (newNode.compareTo(tail) > 0) {
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
        }

        // Otherwise, find the correct position to insert
        else {
            Node<T> currentNode = head.getNext();

            // Find the first node that is greater than or equal to the new node
            while (currentNode != null && newNode.compareTo(currentNode) > 0) {
                currentNode = currentNode.getNext();
            }

            // If the node already exists, increase its count
            if (currentNode != null && newNode.compareTo(currentNode) == 0) {
                currentNode.addCount(1);
                return;
            }

            // Insert the new node before currentNode.
            // Before: A <-> P <-> C   (C is currentNode; P is its previous node)
            newNode.setNext(currentNode);
            // Step 1: A <-> P <-> C and X -> C

            newNode.setPrevious(currentNode.getPrevious());
            // Step 2: A <-> P <-> C and P <-> X -> C

            currentNode.getPrevious().setNext(newNode);
            // Step 3: A <-> P <-> X -> C

            currentNode.setPrevious(newNode);
            // Step 4: A <-> P <-> X <-> C
        }

        size++;
    }

    /**
     * Searches the list for an element equal to the specified data.
     *
     * @param data the element to search for
     * @return the node containing the matching element, or null if not found
     */
    public Node<T> search(T data) {

        Node<T> currentNode = head;

        while (currentNode != null
                && (data == null || currentNode.getData().compareTo(data) != 0)) {
            currentNode = currentNode.getNext();
        }

        return currentNode;
    }

    /**
     * Gets the number of elements in the list.
     *
     * @return the number of elements
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the largest count among the nodes in the list.
     *
     * @return the largest node count, or 0 if the list is empty
     */
    public int getMaxCount() {
        int maxCount = 0;
        Node<T> currentNode = head;

        while (currentNode != null) {
            if (currentNode.getCount() > maxCount) {
                maxCount = currentNode.getCount();
            }
            currentNode = currentNode.getNext();
        }

        return maxCount;
    }

    /**
     * Removes the first element equal to the specified data.
     *
     * @param data the element to remove
     * @return true if an element was removed; false otherwise
     */
    public boolean remove(T data) {

        boolean success = false;

        // Prevents searching for null
        if(data == null) {
            return success;
        }

        Node<T> currentNode = head;

        // Look for data node until list is empty
        Node<T> targetNode = new Node<>(data);
        while(currentNode != null && currentNode.compareTo(targetNode) != 0) {
            currentNode = currentNode.getNext();
        }

        // If data is found
        if(currentNode != null) {
            if (currentNode.getCount() > 1) {
                currentNode.addCount(-1);
                return true;
            }

            // If data is head
            if(currentNode == head) {
                head = currentNode.getNext();

                if (head == null) {
                    tail = null;
                } else {
                    head.setPrevious(null);
                }
            }

            // If data is tail pointer
            else if(currentNode == tail) {
                tail = currentNode.getPrevious();
                tail.setNext(null);
            }

            // Else remove from middle
            else {
                currentNode.getPrevious().setNext(currentNode.getNext());
                currentNode.getNext().setPrevious(currentNode.getPrevious());
            }

            currentNode.setNext(null);
            currentNode.setPrevious(null);

            // Successfully removed node
            size--; // Decrese size
            success = true;
        }

        return success;
    }

    /**
     * Use lambda to visit each element in the list and
     * performs a specified action.
     *
     * @param action the action to perform on each element
     */
    public void traverse(Consumer<T> action) {
        Node<T> currentNode = head;

        while (currentNode != null) {
            action.accept(currentNode.getData());
            currentNode = currentNode.getNext();
        }
    }
}


