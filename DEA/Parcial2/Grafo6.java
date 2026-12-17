import java.util.*;

public class Grafo6{
    public class Konpiladorea {
        HashMap<String, ArrayList<String>> mendekotasunak;
        public boolean zuzenaDa(String prog){
            HashSet<String> bisitauta = new HashSet<>();
            Queue<String> ilara = new LinkedList<>();
            ilara.add(prog);
            bisitauta.add(prog);
            boolean zuzena = true;
            while (!ilara.isEmpty() && zuzena){
                String unekoa = ilara.remove();
                if(mendekotasunak.containsKey(unekoa)) {
                    for(String programak : mendekotasunak.get(unekoa)) {
                       if(!bisitauta.contains(programak)){
                           bisitauta.add(programak);
                           ilara.add(programak);
                       }
                    }
                }
                else{zuzena = false;}
            }
            return zuzena;
        }
// Postbaldintza: emaitza true “prog” programak erabiltzen dituen programa GUZTIAK
// definituta baldin badaude, eta false bestela
    }
}
