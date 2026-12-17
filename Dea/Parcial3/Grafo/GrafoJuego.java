package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class GrafoJuego {
    private HashMap<Integer, ArrayList<Casilla>> adyacentes;
    public static class Casilla {
        int valor;
        String color;

        public Casilla(int valor, String color) {
            this.valor = valor;
            this.color = color;
        }
    }
    public static class SimpleLinkedList<T> extends LinkedList<T> {
        public void addToFront(T elem) {
            this.addFirst(elem);
        }
    }

    public SimpleLinkedList<Casilla> camino(Casilla comienzo, Casilla destino) {
        SimpleLinkedList<Casilla> resultado = new SimpleLinkedList<>();
        if (comienzo == null || destino == null) {
            return resultado;
        }
        Map<Integer, Casilla> anterior = new HashMap<>();
        Queue<Casilla> cola = new ArrayDeque<>();
        anterior.put(comienzo.valor, null);
        cola.add(comienzo);

        while (!cola.isEmpty() && !anterior.containsKey(destino.valor)) {
            Casilla actual = cola.remove();
            ArrayList<Casilla> vecinas = adyacentes.get(actual.valor);
            if (vecinas == null) {
                continue;
            }
            for (Casilla vecina : vecinas) {
                if (!actual.color.equals(vecina.color) && !anterior.containsKey(vecina.valor)) {
                    anterior.put(vecina.valor, actual);
                    cola.add(vecina);
                }
            }
        }

        if (!anterior.containsKey(destino.valor)) {
            return resultado;
        }

        Casilla actual = destino;
        while (actual != null) {
            resultado.addToFront(actual);
            actual = anterior.get(actual.valor);
        }
        return resultado;
    }
}