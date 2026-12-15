package Dea.Parcial3.zuhaitzak;

public class Ariketa4<T> {

    protected T content;
    protected Ariketa4<T> left;
    protected Ariketa4<T> right;

    public Ariketa4(T content) {
        this.content = content;
    }

    public Ariketa4<T> ispilu() {
        return ispilu(this);
    }

    private Ariketa4<T> ispilu(Ariketa4<T> emaitza) {
        if (emaitza == null) {
            return null;
        }

        Ariketa4<T> berria = new Ariketa4<>(emaitza.content);
        berria.left = ispilu(emaitza.right);
        berria.right = ispilu(emaitza.left);
        
        return berria;
    }
}