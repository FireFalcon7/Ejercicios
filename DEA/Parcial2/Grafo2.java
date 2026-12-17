import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Grafo2 {
    public class GraphAL<T>  extends GraphADT<T> {
        protected final int DEFAULT_CAPACITY = 100;
        protected int numVertices; // number of vertices in the graph
        protected LinkedList<Integer>[] adjList; // adjacency list
        protected T[] vertices; // values of vertices

        public int index(Pertsona t) {
            int i = 0;
            while (t!=vertices[i]) {
                i++;
            }
            return i;
        }
        public class Pertsona{
            String izena;
        }
        public class PertsonenGrafoa extends GraphAL<Pertsona> {
            public int banatu(int kantitatea, int n, Pertsona p){
                int[] distantzia = new int[numVertices];
                Arrays.fill(distantzia, -1);
                Queue<Integer> ilara = new LinkedList<>();
                int hasiera = index(p);

                distantzia[hasiera] = 0;
                ilara.add(hasiera);
                int senideKopurua = 0;
                while (!ilara.isEmpty()) {
                    int unekoa = ilara.remove();
                    if (distantzia[unekoa] < n) {
                        for (int auzokoa : adjList[unekoa]) {
                            if (distantzia[auzokoa] == -1) {
                                distantzia[auzokoa] = distantzia[unekoa] + 1;
                                senideKopurua++;
                                ilara.add(auzokoa);
                            }
                        }
                    }
                }
                if (senideKopurua == 0) {
                    return 0;
                }
                return kantitatea / senideKopurua;
            }
            }
        }

    private class GraphADT<T> {
    }
// pre: n > 0, eta ondarea banatuko den pertsonen ahaidetasun-maila
// adierazten du
// post: emaitza ondarea jasoko duten pertsonen diru-kopurua izango da
// Hori kalkulatzeko, emandako kantitatea p petsonatik n distantzia
// edo txikiagora dauden persona-kopuruaren artean zatituta lortuko da
        }

