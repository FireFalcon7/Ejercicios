
public class Zuhaitza5 {
    public class LinkedList{
        LinkedNode first;
        LinkedNode last;
    }
    public class LinkedNode{
        Object data;
        LinkedNode next;
    }
    public LinkedList listaOrdenatua(BinaryTree a1){
        LinkedList emaitza = new LinkedList();
        listaOrdenatua(a1.root, emaitza);
        return emaitza;
    }
    private void listaOrdenatua(BinaryTreeNode a1, LinkedList emaitza){
        if(a1!=null){
            listaOrdenatua(a1.left,emaitza);
            LinkedNode berria = new LinkedNode();
            berria.data=a1.info;
            if(emaitza.first == null){
                emaitza.first = berria;
                emaitza.last = berria;
            }
            else{
                emaitza.last.next = berria;
                emaitza.last = berria;
            }
            listaOrdenatua(a1.right,emaitza);
        }
    }
}
