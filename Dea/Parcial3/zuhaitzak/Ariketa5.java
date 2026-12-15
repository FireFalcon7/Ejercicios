package Dea.Parcial3.zuhaitzak;

public class Ariketa5<T> {

    public static class LinkedList<T> {
        LinkedNode<T> first;
        LinkedNode<T> last;
        public void addlast(T berria){
            if (first==null) {
                first.data = berria;
            }else if (first.next==null) {
                last.data = berria;
                first.next = last;
            }else{
                LinkedNode current= first;
                while(current.next != last){
                    current = current.next;
                }
                LinkedNode<T> berria = new LinkedNode<T>(last.data, last);
            }
        }
    }

    public static class LinkedNode<T> {
        T data;
        LinkedNode<T> next;

        public LinkedNode(T data) {
            this.data = data;
        }
    }

    private class BinaryTreeNode {
        protected T content;
        protected BinaryTreeNode left;
        protected BinaryTreeNode right;
    }

    protected BinaryTreeNode root;

    public LinkedList<T> listaOrdenatua() {
        LinkedList<T> a= new LinkedList<T>();
        return listaOrdenatua(a,root);
    }
    private LinkedList<T> listaOrdenatua(LinkedList<T> a, BinaryTreeNode r){
        if (a==null) {
            return null;
        }
        listaOrdenatua(a,r.left);
        a.addlast(r.content);
        listaOrdenatua(a,r.right);
        return a;
    }
}