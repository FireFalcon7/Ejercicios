import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Grafo5 {
    public class KontaktuSarea {
        private boolean[][] adjMatrix; //adjacency matrix
        public int lagungarriena(ArrayList<Integer> pertsonak) {
            int n = adjMatrix.length;
            int[] zenbat = new int[n];
            for (Integer p : pertsonak) {
                boolean[] bisitatua = new boolean[n];
                Queue<Integer> ilara = new LinkedList<Integer>();
                bisitatua[p] = true;
                ilara.add(p);
                while (!ilara.isEmpty()) {
                    int unekoa = ilara.remove();
                    for (int j = 0; j < n; j++) {
                        if (adjMatrix[unekoa][j] && !bisitatua[j]) {
                            bisitatua[j] = true;
                            ilara.add(j);
                            if (bateragarriakDira(p, j)) zenbat[j]++;
                        }
                    }
                }
            }
            int onena = 0;
            for (int i = 1; i < n; i++)
                if (zenbat[i] > zenbat[onena]) onena = i;   // empate → índice menor
            return onena;
        }
        private boolean bateragarriakDira(Integer p1, Integer p2){
//POST: p1 eta p2 bateragarriak diren itzultzen du. EZ DA INPLEMENTATU BEHAR
            return true;
        }
    }
}
