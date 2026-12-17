package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.Queue;

public class Konekzioa {
    protected int numVertices;
    protected boolean[][] adjMatrix;
    protected String[] vertices;

    public boolean konektatutaDago() {
        if (adjMatrix==null) {
            return false;
        }
        for (int i = 0; i < numVertices; i++) {
            boolean[] bisitua = new boolean[numVertices];
            Queue<Integer> ilara = new ArrayDeque<>();

            bisitua[i]= true;
            ilara.add(i);

            while (!ilara.isEmpty()) {
                int current = ilara.remove();
                for (int j = 0; j < numVertices; j++) {
                    if (adjMatrix[current][j]&& !bisitua[j]) {
                        bisitua[j]= true;
                        ilara.add(j);
                    }
                }
            }
            
            for (boolean a : bisitua) {
                if (!a) {
                    return false;
                }
            }
        }
        return true;
    }
}