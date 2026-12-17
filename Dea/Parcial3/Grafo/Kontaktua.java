package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class Kontaktua {
    protected int numVertices;
    protected boolean[][] adjMatrix;
    protected int[] vertices;


    public int index(int p) {
        return 0;
    }

    public boolean bateragarriakDira(int p1, int p2) {
        return false;
    }

    public int lagungarriena(ArrayList<Integer> beharDutenak){
        int[] emaitza = new int[numVertices];
        if (beharDutenak == null || beharDutenak.isEmpty()) {
            return -1;
        }
        for (Integer pertsona : beharDutenak) {
            
            boolean[] bisitatua = new boolean[numVertices];
            Queue<Integer> ilara = new ArrayDeque<>();
            int hasiera = index(pertsona);
    
            bisitatua[hasiera]= true;
            ilara.add(hasiera);

            while (!ilara.isEmpty()) {
                int current= ilara.remove();
                for (int i = 0; i < numVertices; i++) {
                    if (adjMatrix[current][i] && !bisitatua[i]) {
                        bisitatua[i]= true;
                        ilara.add(i);
                        if (bateragarriakDira(current, pertsona)) {
                            emaitza[i]++;
                        }
                    }
                }
            }

        }
        int maxIndizea = 0;
        for (int i = 1; i < numVertices; i++) {
            if (emaitza[i] > emaitza[maxIndizea]) {
                maxIndizea = i;
            }
        }
        return vertices[maxIndizea];
    }
}