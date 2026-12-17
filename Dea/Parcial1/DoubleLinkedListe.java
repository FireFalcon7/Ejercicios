public class DoubleLinkedListe<T> {
    public class PertsonenZerrenda {
        String[] pertsonak;
        String[][] erosketak;
    }

    public class Node {
        String data;
        Node next;
    }

    public class DoubleNode {
        String data;
        DoubleNode prev;
        DoubleNode next;
        Node erosketak;
    }

    DoubleNode first;

    public void zerrendaLortu(PertsonenZerrenda l) {
        DoubleNode berria = new DoubleNode();
        berria.data = l.pertsonak[0];
        this.first = berria;
        sortuSublista(l, 0, berria);
        DoubleNode current = berria;
        for (int i = 1; i < l.pertsonak.length; i++) {
            DoubleNode berriak = new DoubleNode();
            berriak.data = l.pertsonak[i];
            berriak.prev = current;
            current.next = berriak;
            sortuSublista(l, i, berriak);
            current = current.next;
        }
    }
    public void sortuSublista(PertsonenZerrenda l, int sin, DoubleNode conexioa){
        Node berria = new Node();
        berria.data = l.erosketak[sin][0];
        conexioa.erosketak = berria;
        Node current = berria;
        for (int i = 1; i < l.erosketak[sin].length; i++) {
            Node berriak = new Node();
            berriak.data = l.erosketak[sin][i];
            current.next = berriak;
            current = current.next;
        }
        current.next = berria;
    }
}