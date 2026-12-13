package dataStructures;

public class BSTBreadthFirstIterator<K,V> implements Iterator<Entry<K,V>>{
    protected BSTNode<Entry<K,V>> root;

    protected Queue<BSTNode<Entry<K,V>>> q;
    BSTBreadthFirstIterator(BSTNode<Entry<K,V>> root) {
        this.root = root;
        rewind();
    }
    @Override
    public boolean hasNext() {
        return !q.isEmpty();
    }
    //O(1)
    @Override
    public Entry<K, V> next() throws NoSuchElementException {
        if(!hasNext()) throw new NoSuchElementException();
        BSTNode<Entry<K,V>> node = q.dequeue();
        if(node.getLeft()!=null)
            q.enqueue(node.getLeft());
        if(node.getRight()!=null)
            q.enqueue(node.getRight());
        return node.element;
    }

    @Override
    public void rewind() {
        q = new QueueInList<>();
        q.enqueue(root);
    }
}
