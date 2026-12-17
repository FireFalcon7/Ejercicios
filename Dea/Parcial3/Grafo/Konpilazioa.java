package Dea.Parcial3.Grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Queue;

public class Konpilazioa {
    HashMap<String, ArrayList<String>> mendekotasunak;

    public boolean zuzenaDa(String prog) {
        if (prog == null || mendekotasunak == null || !mendekotasunak.containsKey(prog)) {
            return false;
        }

        HashSet<String> bisitatua = new HashSet<>();
        Queue<String> ilara = new ArrayDeque<>();

        bisitatua.add(prog);
        ilara.add(prog);

        while (!ilara.isEmpty()) {
            String current = ilara.remove();
            ArrayList<String> currentArrayList = mendekotasunak.get(current);
            if (currentArrayList != null) {
                return false;
            }
            for (String pProg : currentArrayList) {
                if (pProg == null || !mendekotasunak.containsKey(pProg)) {
                    return false;
                }
                if (!bisitatua.contains(pProg)) {
                    bisitatua.add(pProg);
                    ilara.add(pProg);
                }
            }
        }

        return true;
    }
}