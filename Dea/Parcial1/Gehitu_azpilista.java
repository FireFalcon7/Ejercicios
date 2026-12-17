public class Gehitu_azpilista<T extends Comparable<T>> {
    DoubleNode<T> first;

    private class DoubleNode<T> {
        T data;
        DoubleNode<T> next;
        DoubleNode<T> prev;
    }

    public static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
        }
    }

    public static class OrderedLinkedList<T extends Comparable<T>> {
        Node<T> first;

        public void gehituOrdenatua(T data) {
            Node<T> berria = new Node<>(data);
            if (first == null || data.compareTo(first.data) <= 0) {
                berria.next = first;
                first = berria;
            } else {
                Node<T> current = first;
                while (current.next != null && current.next.data.compareTo(data) < 0) {
                    current = current.next;
                }
                berria.next = current.next;
                current.next = berria;
            }
        }
    }

    public Gehitu_azpilista<T> gehituAzpiLista(OrderedLinkedList<T> azpilista1, OrderedLinkedList<T> azpilista2) {
        Gehitu_azpilista<T> emaitza = new Gehitu_azpilista<>();
        Node<T> current1 = (azpilista1 != null) ? azpilista1.first : null;
        Node<T> current2 = (azpilista2 != null) ? azpilista2.first : null;
        DoubleNode<T> current = null;

        while (current1 != null || current2 != null) {
            T dataBerria;

            if (current1 == null) {
                dataBerria = current2.data;
                current2 = current2.next;
            } else if (current2 == null) {
                dataBerria = current1.data;
                current1 = current1.next;
            } else if (current1.data.compareTo(current2.data) <= 0) {
                dataBerria = current1.data;
                current1 = current1.next;
            } else {
                dataBerria = current2.data;
                current2 = current2.next;
            }

            DoubleNode<T> berria = new DoubleNode<>();
            berria.data = dataBerria;

            if (emaitza.first == null) {
                emaitza.first = berria;
                berria.next = berria;
                berria.prev = berria;
                current = berria;
            } else {
                berria.prev = current;
                berria.next = emaitza.first;
                current.next = berria;
                emaitza.first.prev = berria;
                current = berria;
            }
        }
        return emaitza;
    }
}