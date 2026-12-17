public class BinaryTreeNode<T> {
    public T info;
    public BinaryTreeNode<T> left;
    public BinaryTreeNode<T> right;

    public BinaryTreeNode(T info) {
        this.info = info;
        this.left = null;
        this.right = null;
    }

    public BinaryTreeNode(T info, BinaryTreeNode<T> left, BinaryTreeNode<T> right) {
        this.info = info;
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return this.left == null && this.right == null;
    }
}