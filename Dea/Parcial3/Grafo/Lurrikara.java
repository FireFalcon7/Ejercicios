package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class Lurrikara {
    protected final int DEFAULT_CAPACITY = 100;
    protected int numVertices;
    protected boolean[][] adjMatrix;
    protected String[] vertices;

    public int index(String t) {
        return 0;
    }

    public ArrayList<String> kaltetutakoak(int intentsitatea, String l) {
        ArrayList<String> emaitza = new ArrayList<String>();
        if (intentsitatea < 1) {
            return emaitza;
        }
        int hasiera = index(l);
        if (hasiera == -1) {
            return emaitza;
        }

        boolean[] bisitatua = new boolean[numVertices];
        double[] indarra = new double[numVertices];
        Queue<Integer> ilara = new ArrayDeque<>();

        bisitatua[hasiera] = true;
        indarra[hasiera] = intentsitatea;
        ilara.add(hasiera);
        emaitza.add(vertices[hasiera]);

        while (!ilara.isEmpty()) {
            int current = ilara.remove();
            double hurrengoIndarra = indarra[current] / 2.0;
            if (hurrengoIndarra >= 1.0) {
                for (int i = 0; i < numVertices; i++) {
                    if (adjMatrix[current][i] && !bisitatua[i]) {
                        bisitatua[i] = true;
                        indarra[i] = hurrengoIndarra;
                        ilara.add(i);
                        emaitza.add(vertices[i]);
                    }
                }
            }
        }
        return emaitza;
    }
}