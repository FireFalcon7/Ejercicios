package Dea.Parcial3.zuhaitzak;

public class HostoakMailan<T> {
    protected BinaryTreeNode<T> root;

    public static class BinaryTreeNode<T> {
        protected T element;
        protected BinaryTreeNode<T> left, right;
    }

    public int zenbatHostoMailan(int maila) {
        return zenbatHostoMailan(maila, root);
    }

    private int zenbatHostoMailan(int maila, BinaryTreeNode<T> node) {
        if (node == null || maila < 0) {
            return 0;
        }
        if (maila == 0) {
            if (node.left == null && node.right == null) {
                return 1;
            }
            return 0;
        }
        int kontagaiLeft = zenbatHostoMailan(maila - 1, node.left);
        int kontagaiRight = zenbatHostoMailan(maila - 1, node.right);
        return kontagaiLeft + kontagaiRight;
    }
}