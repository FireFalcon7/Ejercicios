package Dea.Parcial3;

public class bintre<T> {
    protected  class BinaryTreeNode {
        protected T content;
        protected BinaryTreeNode left;
        protected BinaryTreeNode right;

        protected  BinaryTreeNode(T content) {
            this.content = content;
        }
    }
    protected BinaryTreeNode root;
    public bintre<T> ispilu() {
        bintre<T> ispilatua = new bintre<>();
        ispilatua.root = ispilatua.ispilu(this.root);
        return ispilatua;
    }

    private BinaryTreeNode ispilu(BinaryTreeNode ispilatua) {
        if(ispilatua==null){
            return null;
        }
        if(ispilatua.right==null && ispilatua.left == null){
            return  ispilatua;
        }else{
            BinaryTreeNode temp = ispilatua.left;
            ispilatua.left = ispilatua.right;
            ispilatua.right = temp;
            if(ispilatua.left!=null){
                ispilu(ispilatua.left);
            }
            if(ispilatua.right!=null){
                ispilu(ispilatua.right);
            }
        }
        return  ispilatua;
    }
}