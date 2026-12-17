import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Grafo3 {
    public class ACMEGrafoa {
        boolean[][] adjMatrix;
        String[] vertices;
        int numVertices;

        public ArrayList<String> lortuBazkideAktiboak(String bazkide, ArrayList<String> ezAktiboak)
        {
            ArrayList<String> emaitza = new ArrayList<>();
            boolean[] aktiboa = new boolean[numVertices];
            boolean[] bisitatua = new boolean[numVertices];
            Queue<Integer> ilara = new LinkedList<>();
            int hasiera = -1;

            for(int i = 0; i< numVertices;i++){
                aktiboa[i] = !ezAktiboak.contains(vertices[i]);
                if (vertices[i].equals(bazkide)){
                    hasiera = i;
                }
            }

            bisitatua[hasiera] = true;
            ilara.add(hasiera);
            while (!ilara.isEmpty()){
                int unekoa = ilara.remove();
                emaitza.add(vertices[unekoa]);
                for (int i = 0; i < numVertices; i++){
                    if (adjMatrix[unekoa][i]&&aktiboa[i] && !bisitatua[i]){
                        bisitatua[i] = true;
                        ilara.add(i);
                    }
                }
            }
            return emaitza;
        }
//TODO
// aurre: bazkidea grafoan dago
// post: bazkide horri lagundu ahal dioten zerrenda bueltatuko du
// (“bazkide” elementutik atzigarri, bazkide aktiboen
// bitartez)

    }
}
