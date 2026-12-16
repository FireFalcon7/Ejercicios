package Dea.Parcial3.Grafo;

import java.util.LinkedList;

public class GrafoJuego {

    public static class Adyacente {
        Nodo destino;
        int coste;
    }

    public static class Nodo {
        String clave;
        LinkedList<Adyacente> adyacentes;
    }

    LinkedList<Nodo> nodos;

    public boolean hayCamino(Nodo origen, Nodo destino, int presupuesto) {
        if (origen == null || destino == null || presupuesto < 0) {
            return false;
        }
        LinkedList<Nodo> visitados = new LinkedList<Nodo>();
        return hayCamino(origen, destino, presupuesto, visitados);
    }

    private boolean hayCamino(Nodo actual, Nodo destino, int presupuesto, LinkedList<Nodo> visitados) {
        if (presupuesto < 0) {
            return false;
        }
        if (actual.equals(destino)) {
            return true;
        }
        visitados.add(actual);
        if (actual.adyacentes != null) {
            for (Adyacente ady : actual.adyacentes) {
                if (!visitados.contains(ady.destino)) {
                    if (hayCamino(ady.destino, destino, presupuesto - ady.coste, visitados)) {
                        return true;
                    }
                }
            }
        }
        visitados.remove(actual);
        return false;
    }
}