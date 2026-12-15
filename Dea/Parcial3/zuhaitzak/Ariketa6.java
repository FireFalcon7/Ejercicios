package Dea.Parcial3.zuhaitzak;

public class Ariketa6<T> {
    protected T content;
    protected Ariketa6<T> left;
    protected Ariketa6<T> right;

    public Ariketa6(T content) {
        this.content = content;
    }

    public Ariketa6<T> sortuBZBOrekatua(T[] taula) {
        if (taula == null || taula.length == 0) {
            return null;
        }
        return sortuBZBOrekatua(taula, 0, taula.length - 1);
    }

    private Ariketa6<T> sortuBZBOrekatua(T[] taula, int hasiera, int amaiera) {
        if (hasiera > amaiera) {
            return null;
        }
        int erdia = (hasiera + amaiera) / 2;
        Ariketa6<T> nodo = new Ariketa6<T>(taula[erdia]);
        nodo.left = sortuBZBOrekatua(taula, hasiera, erdia - 1);
        nodo.right = sortuBZBOrekatua(taula, erdia + 1, amaiera);
        return nodo;
    }
}