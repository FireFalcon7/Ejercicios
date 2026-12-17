public class Zuhaitza3 {
    public int adabegiKop(BinaryTree a1, int i){
        return adabegiKop(a1.getRoot(), i);
    }
    private int adabegiKop(BinaryTreeNode a1, int i){
        if(a1==null || i<=0){return 0;}
        else if(i ==1){
            return 1;
        }
        else{
            int ezk = adabegiKop(a1.left,i-1);
            int esk = adabegiKop(a1.right, i-1);
            return esk+ezk;
        }
    }
}
