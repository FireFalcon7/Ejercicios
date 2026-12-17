import java.util.Queue;
import java.util.ArrayList;
import java.util.Stack;

public class Tallerra {
    public static class Coche{
        String matricula;
        int tiempo;
        boolean larria;
    }
    public static int simularTaller(Queue<Coche> colaEspera){
        Stack<String> bahiaAux = new Stack<>();
        Coche reparando = null;
        int reparados = 0;
        int recAux = 0;
        while(!colaEspera.isEmpty()|| reparando != null){
                Coche urrengoa = colaEspera.remove();
                if (reparando == null && !colaEspera.isEmpty()) {
                    reparando = urrengoa;
                } else if (reparando != null && !reparando.larria && urrengoa.larria) {
                    if (reparando.tiempo > 0) {
                        bahiaAux.push(reparando.matricula);
                        colaEspera.add(reparando);
                    }
                        reparando = urrengoa;
                }
                if (reparando != null) {
                    reparando.tiempo--;

                    if (reparando.tiempo <= 0) {
                        reparando = null;
                        reparados++;
                        if (!bahiaAux.isEmpty()) {
                            bahiaAux.pop();
                            recAux++;
                        }
                    }
                }
            }
        return reparados;
    }
}
