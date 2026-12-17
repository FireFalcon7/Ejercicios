import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Grafo1 {

    public class Graph {
        protected final int DEFAULT_CAPACITY = 100;
        protected static int numVertices; // number of vertices in the graph
        protected static boolean[][] adjMatrix; // adjacency matrix
        protected static String[] vertices; // values of vertices
        public int index;
    } // EZ DA INPLEMENTATU BEHAR!

    // aurre: elementua grafoan dago
    // post “vertices” arrayan t-ren posizioa emango du
    public ArrayList<String> kaltetutakoak(int intentsitatea, String l) {
        ArrayList<String> kaltetuak = new ArrayList<>();
        int epizentroa = index(l);
        if (epizentroa == 1 || intentsitatea < 0) {
            return kaltetuak;
        } else {
            boolean[] bistaratuak = new boolean[Graph.numVertices];
            int[] distantzia = new int[Graph.numVertices];
            Queue<Integer> cola = new LinkedList<>();

            bistaratuak[epizentroa] = true;
            distantzia[epizentroa] = 0;
            cola.add(epizentroa);

            while (!cola.isEmpty()) {
                int k = cola.poll();
                kaltetuak.add(Graph.vertices[k]);
                if (distantzia[k] < intentsitatea) {
                    for (int i = 0; i < Graph.numVertices; i++) {
                        if (Graph.adjMatrix[k][i] && !bistaratuak[i]) {
                            bistaratuak[i] = true;
                            distantzia[i] = distantzia[k] + 1;
                            cola.add(i);
                        }
                    }
                }
            }
        }
        return kaltetuak;
        // aurre: “intentsitatea” parametroak lurrikararen indarra ematen du
        // “l” lurrikara gertatu den lurraldea
        // post: emaitza kaltetutako lurraldeen zerrenda da
        // Lurralde bat kaltetua izango da lurrikararen intentsitatea 1 edo altuagoa
        // baldin bada.
        // Lurrikararen intentsitatea erdira jaitsiko da lurralde batetik ondokoetara
        // pasatzen denean.
    }
    public int index(String l){
        return 0;
    }
}

