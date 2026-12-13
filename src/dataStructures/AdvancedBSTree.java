package dataStructures;

/**
 * Advanced BSTree Data Type implementation
 * @author AED team
 * @version 1.0
 * @param <K> Generic type Key, must extend comparable
 * @param <V> Generic type Value 
 */
public abstract class AdvancedBSTree<K extends Comparable<K>, V> extends BinarySearchTree<K,V>
{

    /**
     * Performs a single left rotation rooted at Y node.
     * Node X was a  right  child  of Y before the  rotation,
     * then Y becomes the left child of X after the rotation.
     * @param Y - root of the rotation
     * @pre: Y has a right child
     */
    protected void rotateLeft( BSTNode<Entry<K,V>> Y)
    {
        // TODO
        //  a single rotation modifies a constant number of parent-child relationships,
        //  it can be implemented in O(1) time
        BSTNode<Entry<K,V>> P = Y.getParent();          //parent of Y
        BSTNode<Entry<K,V>> X = Y.getRight();           //right child of Y
        BSTNode<Entry<K,V>> leftChildX = X.getLeft();   //left child of X

        X.setLeft(Y);
        Y.setParent(X);
        Y.setRight(leftChildX);
        if (leftChildX != null) leftChildX.setParent(Y);

        X.setParent(P);
        if (P == null) root = X;
        else if (Y == P.getRight()) P.setRight(X);
        else P.setLeft(X);
    }


    /**
     * Performs a single right rotation rooted at Y node.
     * Node X was a  left  child  of Y before the  rotation,
     * then Y becomes the right child of X after the rotation.
     * @param Y - root of the rotation
     * @pre: Y has a left child
     *            P         P (if P == null, x is the new root)
     *           |         |
     *           Y         X
     *         /  \       / \
     *        X   rt1   lt   Y
     *      /  \           /  \
     *     lt  rt2       rt2  rt1
     */
    protected void rotateRight( BSTNode<Entry<K,V>> Y)
    {
        // TODO
        //  a single rotation modifies a constant number of parent-child relationships,
        //  it can be implemented in O(1) time
        BSTNode<Entry<K,V>> P = Y.getParent();          //parent of Y
        BSTNode<Entry<K,V>> X = Y.getLeft();            //left child of Y
        BSTNode<Entry<K,V>> rightChildX = X.getRight(); //right child of X

        X.setRight(Y);
        Y.setParent(X);
        Y.setLeft(rightChildX);
        if (rightChildX != null) rightChildX.setParent(Y);

        X.setParent(P);
        if (P == null) root = X;
        else if (Y == P.getRight()) P.setRight(X);
        else P.setLeft(X);
    }

    /**
     * Performs a tri-node restructuring (a single or double rotation rooted at X node).
     * Assumes the nodes are in one of following configurations:
     *
     * @param X - root of the rotation
     * <pre>
     *          z=c       z=c        z=a         z=a
     *         /  \      /  \       /  \        /  \
     *       y=b  t4   y=a  t4    t1  y=c     t1  y=b
     *      /  \      /  \           /  \         /  \
     *    x=a  t3    t1 x=b         x=b  t4       t2 x=c
     *   /  \          /  \       /  \             /  \
     *  t1  t2        t2  t3     t2  t3           t3  t4
     * </pre>
     * @return the new root of the restructured subtree
     */
    protected BSTNode<Entry<K,V>> restructure(BSTNode<Entry<K,V>> X) {
        // the modification of a tree T caused by a trinode restructuring operation
        // can be implemented through case analysis either as a single rotation or as a double rotation.
        // The double rotation arises when position x has the middle of the three relevant keys
        // and is first rotated above its parent Y, and then above what was originally its grandparent Z.
        // In any of the cases, the trinode restructuring is completed with O(1)running time
        //TODO
        BSTNode<Entry<K, V>> parent = X.getParent();                // Parent of X
        BSTNode<Entry<K, V>> grandParent = parent.getParent();      // Grandparent of X
        boolean isLeftChild = (parent.getLeft() == X);
        boolean isParentLeftChild = (grandParent.getLeft() == parent);

        // single rotation
        if(isLeftChild == isParentLeftChild) {
            if(isLeftChild)                 //Left-Left
                rotateRight(grandParent);
            else
                rotateLeft(grandParent);   //Right-Right
            return parent;
        } else { // double rotation
            if (isParentLeftChild) {        //Left-Right
                rotateLeft(parent);
                rotateRight(grandParent);
            } else {                        //Right-Right
                rotateRight(parent);
                rotateLeft(grandParent);
            }
            return X;
        }

    }

}

