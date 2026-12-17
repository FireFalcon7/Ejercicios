
public class Zuhaitza2 {
    public int handiagoa(BinaryTree a1, int i){
        return handiagoa(a1.getRoot(), i);
    }

    private int handiagoa(BinaryTreeNode a1, int i){
        if(a1 != null){
            if(i == 1){return (int)a1.info;}
            else {
                int maxIzq = handiagoa(a1.left, i - 1);
                int maxDer = handiagoa(a1.right, i - 1);
                return Math.max(maxIzq, maxDer);
            }
        }
        else return -1;
    }
}
