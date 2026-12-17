package Dea.Parcial3.zuhaitzak;

public class ZuhaitzAzpi<T> {
    protected BinaryTreeNode<T> root;

    public static class BinaryTreeNode<T> {
        protected T element;
        protected BinaryTreeNode<T> left, right;
    }

    public boolean azpizuhaitzaDa(BinaryTreeNode<T> txikia) {
        return azpizuhaitzaDa(txikia, root);
    }
    private boolean azpizuhaitzaDa(BinaryTreeNode<T> txikia, BinaryTreeNode<T> node) {
        if(node== null&&txikia==null){
             return true; 
        }else if(node== null||txikia==null){
             return false; 
        }else  if (!node.element.equals(txikia.element)) {
            return false;
        }
        return (azpizuhaitzaDa(txikia,node.left)||azpizuhaitzaDa(txikia,node.right));
    }
}