package Dea.Parcial3;
public class BinTree<T> {
    private class BinaryTreeNode<T> {
        protected T content;
        protected BinaryTreeNode<T> left;
        protected BinaryTreeNode<T> right;
    }
    protected BinaryTreeNode<T> root;

    // Método público que llama el usuario/test
    public boolean egituraBera(BinTree<T> besteZuhaitza) {
        if (besteZuhaitza == null) {
            return false;
        }
        return egituraBera(this.root, besteZuhaitza.root);
    }

    // Método privado recursivo para que lo implementes tú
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