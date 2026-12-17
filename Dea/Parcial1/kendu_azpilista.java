public class kendu_azpilista<T> {
    DoubleNode<T> first;
    private class DoubleNode<T> {
     T data;
     DoubleNode<T> next;
     DoubleNode<T> prev;
    }
    protected kendu_azpilista<T> lista;
    public void ezabatuLista(kendu_azpilista<T> azpilista){
        DoubleNode currentAzpi = azpilista.first;
        DoubleNode current = first;
        DoubleNode hasiera = current;
        while (current.next!= hasiera) {
            if (first.data.equals(currentAzpi.data)) {
                first = first.next;
                current.next.prev = current.prev;
                current.prev.next = current.next;
                current = current.next;
                currentAzpi = currentAzpi.next;
            }else if (current.data.equals(currentAzpi.data)) {
                current.next.prev = current.prev;
                current.prev.next = current.next;
                current = current.next;
                currentAzpi = currentAzpi.next;
            }else{
                current= current.next;
            }
        }
    }
    // Aurrebaldintza: “azpilista” uneko listaren zati bat da
    // “azpilista” zerrendako elementuak ordena berean daude lista nagusian
    // Postbaldintza: “azpilista” osoa kendu egin da zerrendatik


}