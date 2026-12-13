package Dea.Parcial3;

public class bintrree<T> {
    private class BinaryTreeNode {
        protected T content;
        protected BinaryTreeNode left;
        protected BinaryTreeNode right;
    }

    protected BinaryTreeNode root;

    public int maxValor(int n) {
        return maxValor(this.root, n);
    }

    private int maxValor(BinaryTreeNode nodo, int n) {
        if (nodo == null) {
            return 0;
        }
        if (n == 1) {
            return ((int)nodo.content);
        }
        int maxleft = maxValor(nodo.left, n - 1);
        int maxright = maxValor(nodo.right, n - 1);
        if (maxleft < maxright) {
            return maxright;
        }else{
            return maxleft;
        }
    }
}