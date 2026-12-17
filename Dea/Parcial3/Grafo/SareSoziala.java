package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Queue;

public class SareSoziala {
    HashMap<String, ArrayList<String>> jarraitzaileak;

    public String influenteena() {
        int kantitateaMax= -1;
        String emaitza= null;
        if (jarraitzaileak==null||jarraitzaileak.isEmpty()) {
            return emaitza;
        }
        
        for (String pertsona : jarraitzaileak.keySet()) {
            int kantitatea = 0;
            HashSet<String> bisitatuta= new HashSet<>();
            Queue<String> ilara = new ArrayDeque<>();

            bisitatuta.add(pertsona);
            ilara.add(pertsona);

            while (!ilara.isEmpty()) {
                String current = ilara.remove();
                if(jarraitzaileak.get(current)!= null){
                    for (String orain : jarraitzaileak.get(current)) {
                        if(!bisitatuta.contains(orain)){
                            kantitatea++;
                            ilara.add(orain);
                            bisitatuta.add(orain);
                        }
                    }
                }
            }
            if (kantitatea>kantitateaMax) {
                kantitateaMax = kantitatea;
                emaitza= pertsona;
            }
            
        }
        return emaitza;
    }
}