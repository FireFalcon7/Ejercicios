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
            if (n<1){
                return 0;
            }
            boolean[] bisitatua = new boolean[numVertices];
            Queue<Integer> konprobatu = new ArrayDeque<>();

            int hasiera = index(p);
            bisitatua[hasiera]= true;
            konprobatu.add(hasiera);
            int banatu= 0;
            while (!konprobatu.isEmpty()) {
                int current = konprobatu.remove();
                
            }
            return n/banatu;
        }
    }
}