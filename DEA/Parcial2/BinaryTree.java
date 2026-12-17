import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree<T> {
    protected BinaryTreeNode<T> root;

    // Constructor 1: Árbol vacío
    public BinaryTree() {
        this.root = null;
    }

    // Constructor 2: Árbol con un único nodo raíz
    public BinaryTree(T rootInfo) {
        this.root = new BinaryTreeNode<>(rootInfo);
    }

    // Constructor 3: Árbol a partir de un dato raíz y dos subárboles
    public BinaryTree(T rootInfo, BinaryTree<T> leftTree, BinaryTree<T> rightTree) {
        BinaryTreeNode<T> leftNode = (leftTree != null) ? leftTree.root : null;
        BinaryTreeNode<T> rightNode = (rightTree != null) ? rightTree.root : null;
        this.root = new BinaryTreeNode<>(rootInfo, leftNode, rightNode);
    }

    public boolean isEmpty() {
        return this.root == null;
    }

    // Número total de nodos

    public int size() {
        return size(this.root);
    }
    private int size(BinaryTreeNode<T> node) {
        if (node == null) {
            return 0;
        }
        return 1 + size(node.left) + size(node.right);
    }

    // Altura del árbol (árbol vacío = -1, solo raíz = 0)

    public int height() {
        return height(this.root);
    }
    private int height(BinaryTreeNode<T> node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // Comprobar si un elemento está en el árbol

    public boolean contains(T elem) {
        return contains(this.root, elem);
    }
    private boolean contains(BinaryTreeNode<T> node, T elem) {
        if (node == null) {
            return false;
        }
        if (node.info.equals(elem)) {
            return true;
        }
        return contains(node.left, elem) || contains(node.right, elem);
    }


    // --- RECORRIDOS ---
    public void preOrder() {
        preOrder(this.root);
        System.out.println();
    }

    private void preOrder(BinaryTreeNode<T> node) {
        if (node != null) {
            System.out.print(node.info + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    public void inOrder() {
        inOrder(this.root);
        System.out.println();
    }

    private void inOrder(BinaryTreeNode<T> node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.info + " ");
            inOrder(node.right);
        }
    }

    public void postOrder() {
        postOrder(this.root);
        System.out.println();
    }

    private void postOrder(BinaryTreeNode<T> node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.info + " ");
        }
    }

    public BinaryTreeNode<T> getRoot() {
        return this.root;
    }

    public void levelOrder() {
        if (this.root == null) {
            return;
        }
        Queue<BinaryTreeNode<T>> queue = new LinkedList<>();
        queue.add(this.root);

        while (!queue.isEmpty()) {
            BinaryTreeNode<T> current = queue.poll();
            System.out.print(current.info + " ");

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        System.out.println();
    }
}