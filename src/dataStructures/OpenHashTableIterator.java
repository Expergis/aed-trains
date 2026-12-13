package dataStructures;
public class OpenHashTableIterator<K extends Comparable<K>, V> implements Iterator<Entry<K, V>>{

    private static final long serialVersionUID = 1L;

    /** The hash table consisting of Dictionary objects*/
    private final Dictionary<K, V>[] table;

    /** Current index in the hash table*/
    private int index;

    /** Current iterator over the dictionary at the current index */
    private Iterator<Entry<K, V>> iterator;

    /**
     * Constructor initializes the iterator with the hash table.
     * @param table The hash table to iterate over.
     */
    public OpenHashTableIterator(Dictionary<K, V>[] table) {
        this.table = table;
        rewind(); // Initialize the iterator
    }

    @Override
    public Entry<K, V> next() throws NoSuchElementException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        // Retrieve the next entry from the current iterator
        Entry<K, V> entry = iterator.next();

        // Move to the next valid iterator if no more entries in current one
        if (!iterator.hasNext()) {
            advance();
        }

        return entry;
    }

    @Override
    public boolean hasNext() {
        return iterator != null && iterator.hasNext();
    }

    @Override
    public void rewind() {
        index = -1;
        iterator = null;
        advance(); // Move to the first valid iterator
    }

    /**
     * Advances the iterator to the next non-null dictionary in the hash table.
     * If exists, sets the iterator to iterate over it. If not iterator = null
     */
    private void advance() {
        do {
            index++;
        } while (index < table.length && table[index] == null); // Skip null dictionaries

        if (index < table.length) {
            iterator = table[index].iterator();
        } else {
            iterator = null; // End of table
        }
    }
}