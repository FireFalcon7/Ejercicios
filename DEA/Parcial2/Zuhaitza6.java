public class Zuhaitza6 {
    public BinaryTree listaOrdenatua(Object[] taula){
        BinaryTree emaitza = new BinaryTree();
        if (taula!=null && taula.length>0) {
            emaitza.root = listaOrdenatua(taula, 0,taula.length-1);
        }
        return emaitza;
    }
    private BinaryTreeNode listaOrdenatua(Object[] taula, int zorua,int pos){
        if(zorua>pos){
            return null;
        }
        else{
            int erdia = (zorua+pos)/2;
            BinaryTreeNode adabegi = new BinaryTreeNode(taula[erdia]);
            adabegi.left = listaOrdenatua(taula, zorua,erdia-1);
            adabegi.right = listaOrdenatua(taula, erdia+1,pos);
            return adabegi;
        }
    }
}
