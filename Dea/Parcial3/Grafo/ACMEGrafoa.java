package Dea.Parcial3.Grafo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class ACMEGrafoa {
    boolean[][] adjMatrix;
    String[] vertices;
    int numVertices;

    public ArrayList<String> lortuBazkideAktiboak(String bazkide, ArrayList<String> ezAktiboak) {
        ArrayList<String> emaitza = new ArrayList<String>();
        if(!bazkideaDago(bazkide, vertices)||!aktiboDago(bazkide,ezAktiboak)){
            return emaitza;
        }
        boolean[] bisitado = new boolean[vertices.length];
        int hasiera = zeinBazkidea(bazkide, vertices);
        Queue<String> laguntzaileak = new LinkedList<String>();

        laguntzaileak.add(vertices[hasiera]);
        bisitado[hasiera] =true;
        emaitza.add(vertices[hasiera]);

        while (!laguntzaileak.isEmpty()) {
            int current= zeinBazkidea(laguntzaileak.remove(),vertices);
            for (int i = 0; i< numVertices;i++) {
                if(adjMatrix[i][current]&&!bisitado[i]){
                    bisitado[i]= true;
                    if (aktiboDago(vertices[i],ezAktiboak)) {
                        laguntzaileak.add(vertices[i]);
                        emaitza.add(vertices[i]);
                    }
                }
            }
        }
        return emaitza;
    }
    public boolean bazkideaDago(String bazkide,String[] vertices){
        for (String p: vertices) {
            if (bazkide.equals(p)) {
                return true;
            }
        }
        return false;
    }
    public int zeinBazkidea(String bazkide,String[] vertices){
        int i =0;
        for (String p: vertices) {
            if (bazkide.equals(p)) {
                return i;
            }
            i++;
        }
        return -1;
    }
    public boolean aktiboDago(String bazkide, ArrayList<String> ezAktiboak) {
        for (int i = 0; i < ezAktiboak.size(); i++) {
            if (bazkide.equals(ezAktiboak.get(i))) {
                return false;
            }
        }
        return true;
    }
}
