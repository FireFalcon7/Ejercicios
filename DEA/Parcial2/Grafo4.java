import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Grafo4 {
    public class Casilla {
        String color; // “blanco” o “negro”
        Integer valor;
    }
    public class GrafoJuego {
        private HashMap<Integer, ArrayList<Casilla>> adyacentes;
        // clave: valor de la casilla
// valor: lista de casillas adyacentes a ella
        public LinkedList<Casilla> camino(Casilla comienzo, Casilla finala){
            LinkedList<Casilla> emaitza = new LinkedList<>();
            HashMap<Integer,Casilla> aurrekoa = new HashMap<>();
            Queue<Casilla> cola = new LinkedList<>();
            aurrekoa.put(comienzo.valor,null);
            cola.add(comienzo);

            while (!cola.isEmpty() && aurrekoa.containsKey(finala)){
                Casilla unekoa = cola.remove();
                ArrayList<Casilla> auzokideak = adyacentes.get(unekoa.valor);
                if(auzokideak != null){
                    for(Casilla a: auzokideak){
                        if (!unekoa.color.equals(a.color) && !aurrekoa.containsKey(unekoa.valor)){
                            aurrekoa.put(a.valor, unekoa);
                            cola.add(a);
                        }
                    }
                }
            }
            if (!aurrekoa.containsKey(finala.valor)){
                return emaitza;
            }
            Casilla actual = finala;
            while (actual != null){
                emaitza.addFirst(actual);
                actual = aurrekoa.get(actual.valor);
            }
            return emaitza;
        }
    }
}
