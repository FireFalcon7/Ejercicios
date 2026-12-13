package Dea.Parcial3;

public class BinSearchTree<T> {

    public static class LinkedList<T> {
        LinkedNode<T> first;
        LinkedNode<T> last;

        public void addLast(T elem) {
            LinkedNode<T> nuevo = new LinkedNode<>();
            nuevo.data = elem;

            if (first == null) {
                first = nuevo;
                last = nuevo;
            } else {
                last.next = nuevo;
                last = nuevo;
            }
        }
    }

    private static class LinkedNode<T> {
        T data;
        LinkedNode<T> next;
    }

    private class BinaryTreeNode {
        protected T content;
        protected BinaryTreeNode left;
        protected BinaryTreeNode right;
    }

    protected BinaryTreeNode root;

    public LinkedList<T> listaOrdenatua() {
        LinkedList<T> emaitza = new LinkedList<>();
        listaOrdenatua(this.root, emaitza);
        return emaitza;
    }

    private void listaOrdenatua(BinaryTreeNode nodo, LinkedList<T> emaitza) {
        if(){}
    }
}