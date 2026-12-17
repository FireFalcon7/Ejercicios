
public class Zuhaitza1{
public boolean egituraBera(BinaryTree a1, BinaryTree a2) {
    return egituraBera(a1.getRoot(), a2.getRoot());
}

private boolean egituraBera(BinaryTreeNode n1, BinaryTreeNode n2) {
    if (n1 == null && n2 == null) {
        return true;
    } else if (n1 == null || n2 == null) {
        return false;
    } else {
        return egituraBera(n1.left, n2.left) && egituraBera(n1.right, n2.right);
    }
}
}
