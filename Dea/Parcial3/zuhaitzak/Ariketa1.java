package Dea.Parcial3.zuhaitzak;

public class Ariketa1<T> {
    private class BinaryTreeNode {
        protected T content;
        protected BinaryTreeNode left;
        protected BinaryTreeNode right;
    }

    protected BinaryTreeNode root;

    public boolean egituraBera(Ariketa1<T> besteZuhaitza) {
        if (besteZuhaitza == null) {
            return false;
        }
        return egituraBera(this.root, besteZuhaitza.root);
    }

    private boolean egituraBera(BinaryTreeNode n1, BinaryTreeNode n2) {
        if (n1 == null && n2 == null) {
            return true;
        }
        if (n1 == null || n2 == null) {
            return false;
        }
        return egituraBera(n1.left, n2.left) && egituraBera(n1.right, n2.right);
    }
}