public class Zuhaitza4 {
    public BinaryTree ispilu(BinaryTree a1){
        BinaryTree emaitza = new BinaryTree();
        emaitza.root = ispilu(a1.root);
        return emaitza;
    }
    private BinaryTreeNode ispilu(BinaryTreeNode a1){
        if(a1 == null){
            return null;
        }
        else{
            BinaryTreeNode ezk = ispilu(a1.right);
            BinaryTreeNode esk = ispilu(a1.left);
            return new BinaryTreeNode<>(a1.info,ezk,esk);
        }
    }
}
