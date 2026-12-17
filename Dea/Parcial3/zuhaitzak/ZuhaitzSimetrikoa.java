package Dea.Parcial3.zuhaitzak;

public class ZuhaitzSimetrikoa<T> {
    protected BinaryTreeNode<T> root;

    public static class BinaryTreeNode<T> {
        protected T element;
        protected BinaryTreeNode<T> left, right;
    }

    public boolean simetrikoaDa() {
        if (root == null) {
            return true;
        }
        return simetrikoaDa(root.left, root.right);
    }

    private boolean simetrikoaDa(BinaryTreeNode<T> a, BinaryTreeNode<T> b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (!a.element.equals(b.element)) {
            return false;
        }
        boolean kanpokoak = simetrikoaDa(a.left, b.right);
        boolean barrukoak = simetrikoaDa(a.right, b.left);
        return kanpokoak && barrukoak;
    }
}