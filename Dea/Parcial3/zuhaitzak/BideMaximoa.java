package Dea.Parcial3.zuhaitzak;

public class BideMaximoa {
    protected BinaryTreeNode<Integer> root;

    public static class BinaryTreeNode<T> {
        protected T element;
        protected BinaryTreeNode<T> left, right;
    }

    public int bideMax() {
        return bideMax(root);
    }
    private int bideMax(BinaryTreeNode<Integer> node){
        if (node== null) {
            return 0;
        }else if(node.left==null && node.right==null){
            return node.element;
        }
        if (node.left == null) {
            return node.element + bideMax(node.right);
        }
        if (node.right == null) {
            return node.element + bideMax(node.left);
        }
        int balioaLeft=bideMax(node.left);
        int balioaRight= bideMax(node.right);
        if (balioaRight<balioaLeft) {
            return balioaLeft+node.element;
        } else {
           return balioaRight+node.element; 
        }
    }
}