package Dea.Parcial3.zuhaitzak;

public class Ariketa7 {

    public static class IkasleID {
        String izena;
        String na;
    }

    public static class IkasleDatuak {
        IkasleID id;
        double nota;
    }

    public static class BinSearchTree<T> {
        protected static class BinaryTreeNode<T> {
            protected T content;
            protected BinaryTreeNode<T> left;
            protected BinaryTreeNode<T> right;
        }

        protected BinaryTreeNode<T> root;
    }

    public void lortuListatuOrdenatua(BinSearchTree<IkasleID> IZ, BinSearchTree<IkasleDatuak> NA) {
        if (IZ == null || NA == null) {
            return;
        }
        inorden(IZ.root, NA.root);
    }

    private void inorden(BinSearchTree.BinaryTreeNode<IkasleID> nodoIZ, BinSearchTree.BinaryTreeNode<IkasleDatuak> rootNA) {
        if (nodoIZ == null) {
            return;
        }
        inorden(nodoIZ.left, rootNA);
        double nota = bilatuNota(rootNA, nodoIZ.content.na);
        System.out.println(nodoIZ.content.izena + " | " + nodoIZ.content.na + " | " + nota);
        inorden(nodoIZ.right, rootNA);
    }

    private double bilatuNota(BinSearchTree.BinaryTreeNode<IkasleDatuak> nodoNA, String na) {
        if (nodoNA == null) {
            return -1;
        }
        int cmp = na.compareTo(nodoNA.content.id.na);
        if (cmp == 0) {
            return nodoNA.content.nota;
        } else if (cmp < 0) {
            return bilatuNota(nodoNA.left, na);
        } else {
            return bilatuNota(nodoNA.right, na);
        }
    }
}