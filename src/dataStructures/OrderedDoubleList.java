package dataStructures;
/**
 * Ordered double list Implementation
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class OrderedDoubleList<K extends Comparable<K>,V> implements Dictionary<K,V>{
    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     *  Node at the head of the list.
     */
    protected DoubleListNode<Entry<K,V>> head;

    /**
     * Node at the tail of the list.
     */
    protected DoubleListNode<Entry<K,V>> tail;

    /**
     * Number of elements in the list.
     */
    protected int currentSize;

    /**
     * Constructor of an empty ordered double list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     */
    public OrderedDoubleList(){
        head = null;
        tail = null;
        currentSize = 0;
    }

    /**
     * Finds the first node in the list with a key greater than or equal to the specified key.
     *
     * @param key The key to search for.
     * @return The node containing an equal or greater key, or null if not found.
     */
    protected DoubleListNode<Entry<K,V>> findNode(K key) {
        DoubleListNode<Entry<K,V>> node = head;
        while ( node != null){
            if (key.compareTo(node.getElement().getKey()) <= 0) {
                return node; // found bigger of equal key
            }
            node = node.getNext();
        }
        return null;
    }

    /**
     * Removes the head node from the list. Updates head to the next node or null if the list becomes empty.
     */
    protected void removeHead() {
        head = head.getNext();
        if (head == null)
            tail = null;
        else
            head.setPrevious(null);
    }

    /**
     * Removes the tail node from the list. Updates tail to the previous node or null if the list becomes empty.
     */
    protected void removeTail() {
        tail = tail.getPrevious();
        if (tail == null)
            head = null;
        else
            tail.setNext(null);
    }

    /**
     * Removes a node from the middle of the list by updating its neighboring nodes.
     *
     * @param node The node to be removed from the list.
     */
    protected void removeMiddleNode(DoubleListNode<Entry<K, V>> node) {
        DoubleListNode<Entry<K,V>> prevNode = node.getPrevious();
        DoubleListNode<Entry<K,V>> nextNode = node.getNext();
        prevNode.setNext(nextNode);
        nextNode.setPrevious(prevNode);
    }

    /**
     * Inserts a new node into the list at the specified position, maintaining order.
     *
     * @param newNode The node to insert.
     * @param node The position where the new node will be inserted before.
     *             If null, the new node is added at the end of the list.
     */
    protected void insertNode(DoubleListNode<Entry<K,V>> newNode, DoubleListNode<Entry<K,V>> node) {
        if (node == null) {
            if ( this.isEmpty() )
                head = newNode;
            else
                tail.setNext(newNode); newNode.setPrevious(tail);
            tail = newNode;
        }
        //put new node before found node, if foundKey == headKey update head to new node
        else {
            DoubleListNode<Entry<K,V>> prevNode = node.getPrevious();
            node.setPrevious(newNode);
            newNode.setNext(node);
            if (prevNode == null) { //prevNode is head
                head = newNode;
            } else {
                prevNode.setNext(newNode);
                newNode.setPrevious(prevNode);
            }
        }
        currentSize++;
    }

    /**Public Methods*/

    @Override
    public V find (K key) {
        DoubleListNode<Entry<K,V>> node = findNode(key);
        if (node != null && node.getElement().getKey().compareTo(key) == 0)
            return node.getElement().getValue();//get node with specified key
        return null;
    }

    @Override
    public V insert (K key, V value) {
        DoubleListNode<Entry<K,V>> node = findNode(key);

        // If the key already exists, update the value
        if (node != null && node.getElement().getKey().compareTo(key) == 0) {
            V oldValue = node.getElement().getValue();
            node.setElement(new EntryClass<>(key, value));
            return oldValue;//return old value
        }

        DoubleListNode<Entry<K, V>> newNode = new DoubleListNode<>(new EntryClass<>(key, value));
        insertNode(newNode, node);// Insert the new node

        return null;//when newNode inserted, return null
    }

    @Override
    public V remove (K key) {
        DoubleListNode<Entry<K,V>> node = findNode(key);
        if (node == null ||node.getElement().getKey().compareTo(key) != 0)
            return null; //node with this key not found

        if ( node == head ) {
            removeHead();
        } else if ( node == tail ) {
            removeTail();
        } else {
            removeMiddleNode(node);
        }
        currentSize--;
        //when node found and removed, return node value
        return node.getElement().getValue();
    }

    @Override
    public int size() {return currentSize;}

    @Override
    public boolean isEmpty() {return currentSize==0;}

    @Override
    public Iterator<Entry<K,V>> iterator() {return new DoubleListIterator<Entry<K,V>>(head, tail);}

}

