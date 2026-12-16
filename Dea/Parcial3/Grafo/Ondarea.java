package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Ondarea {

    public static class Pertsona {
        String izena;
    }

    public static class GraphAL<T> {
        protected final int DEFAULT_CAPACITY = 100;
        protected int numVertices;
        protected LinkedList<Integer>[] adjList;
        protected T[] vertices;

        public int index(T t) {
            return 0;
        }
    }

    public static class PertsonenGrafoa extends GraphAL<Pertsona> {
        public int banatu(int kantitatea, int n, Pertsona p) {
            if (n < 1 || kantitatea == 0) {
                return 0;
            }
            int hasiera = index(p);
            if (hasiera == -1) {
                return 0;
            }

            boolean[] bisitatua = new boolean[numVertices];
            int[] nivel = new int[numVertices];
            Queue<Integer> ilara = new ArrayDeque<>();

            int banaketa = 0;
            bisitatua[hasiera] = true;
            ilara.add(hasiera);
            nivel[hasiera] = 0;

            while (!ilara.isEmpty()) {
                int current = ilara.remove();
                if (nivel[current] < n) {
                    for (int auzokidea : adjList[current]) {
                        if (!bisitatua[auzokidea]) {
                            bisitatua[auzokidea] = true;
                            nivel[auzokidea] = nivel[current] + 1;
                            ilara.add(auzokidea);
                            banaketa++;
                        }
                    }
                }
            }

            if (banaketa == 0) {
                return 0;
            }
            return kantitatea / banaketa;
        }
    }
}