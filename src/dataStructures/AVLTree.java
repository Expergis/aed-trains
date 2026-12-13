package dataStructures;

/**
 * AVL tree implementation
 *
 * @author AED team
 * @version 1.0
 *
 * @param <K> Generic type Key, must extend comparable
 * @param <V> Generic type Value
 */
public class AVLTree<K extends Comparable<K>, V>
    extends AdvancedBSTree<K,V> implements OrderedDictionary<K,V>
{

    protected AVLTree(AVLNode<Entry<K,V>> node) {
        root = node;
    }

    public AVLTree() {
        this(null);
    }

    /**
     * Rebalance method called by insert and remove.  Traverses the path from
     * zPos to the root. For each node encountered, we recompute its height
     * and perform a tri-node restructuring if it's unbalanced.
     * the rebalance is completed with O(log n) running time
     */
    void rebalance(AVLNode<Entry<K,V>> zPos) {
        int oldHeight, newHeight;
        do {
            oldHeight = zPos.getHeight(); // not yet recalculated if internal
            if (!zPos.isBalanced()) { // imbalance detected
                // perform tri-node restructuring, setting p to resulting root,
                // and recompute new local heights after the restructuring
                AVLNode<Entry<K,V>> xPos = zPos.tallerChild().tallerChild();
                zPos = (AVLNode<Entry<K, V>>) restructure(xPos); // tri-node restructure (from parent class)
                ((AVLNode<Entry<K, V>>) zPos.getLeft()).setHeight();  // recompute heights
                ((AVLNode<Entry<K, V>>) zPos.getRight()).setHeight();
            }
            zPos.setHeight();
            newHeight = zPos.getHeight();
            zPos = (AVLNode<Entry<K, V>>) zPos.getParent();
        } while (oldHeight != newHeight && zPos!=null);
    }

    @Override
    public V insert( K key, V value ) {
        AVLNode<Entry<K, V>> node =(AVLNode<Entry<K, V>>) this.findNode(key);
        Entry<K, V> entry = new EntryClass<>(key, value);
        V valueToReturn = null;

        // insert the new Entry (if find(key)==null)
        if ( node == null || node.getElement().getKey().compareTo(key) != 0) {
            AVLNode<Entry<K, V>> newNode = new AVLNode<>(entry);
            this.linkSubtreeInsert(newNode, node);
            currentSize++;
            rebalance(newNode); // rebalance up from the insertion node
        }else { // or set the new value (if find(key)!=null)
            valueToReturn = node.getElement().getValue();
            node.setElement(entry);
        }
        return valueToReturn;
    }

    @Override
    public V remove(K key) {
        V valueToReturn = null;
        AVLNode<Entry<K,V>> node; // father of node where the key was
        AVLNode<Entry<K, V>> nodeToRemove = (AVLNode<Entry<K, V>>) findNode(key);

        // removeNode is the BST remove(key)
        if(nodeToRemove != null && nodeToRemove.getElement().getKey().compareTo(key) == 0) { //(if find(key)==null)
            valueToReturn = nodeToRemove.getElement().getValue();
            node = (AVLNode<Entry<K, V>>) nodeToRemove.getParent();

            if (nodeToRemove.getLeft() == null) {
                linkSubtreeRemove(nodeToRemove.getRight(), node, nodeToRemove);
            } else if (nodeToRemove.getRight() == null) {
                linkSubtreeRemove(nodeToRemove.getLeft(), node, nodeToRemove);
            } else { // Node has two children
                BSTNode<Entry<K, V>> minNode = minNode(nodeToRemove.getRight());
                nodeToRemove.setElement(minNode.getElement()); // Replace with min node's entry
                linkSubtreeRemove(minNode.getRight(), minNode.getParent(), minNode);
            }
            currentSize--;

            if (node != null) {// rebalance up from the node if node is not root
                rebalance(node);
            }
        }

        return valueToReturn;
    }

}
