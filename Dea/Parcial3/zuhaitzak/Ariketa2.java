package Dea.Parcial3.zuhaitzak;

public class Ariketa2<T> {
    protected T content;
    protected Ariketa2<T> left;
    protected Ariketa2<T> right;

    public int maxValor(Ariketa2<T> a, int n) {
        if (a == null) {
            return Integer.MIN_VALUE;
        }
        if (n == 1) {
            return (int) a.content;
        }
        int maxIzq = maxValor(a.left, n - 1);
        int maxDer = maxValor(a.right, n - 1);

        return Math.max(maxIzq, maxDer);
    }
}