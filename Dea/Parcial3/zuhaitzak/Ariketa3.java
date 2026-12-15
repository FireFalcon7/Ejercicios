package Dea.Parcial3.zuhaitzak;

public class Ariketa3<T> {
    protected T content;
    protected Ariketa3<T> left;
    protected Ariketa3<T> right;

    public int adabegiKop(Ariketa3<T> a, int n) {
        int kop = 0;
        return adabegiKop(a,n,kop);
    }
    private int adabegiKop(Ariketa3<T> a, int n, int kop){
        if(a==null){
            return kop;
        }else if (n==1) {
            kop++;
            return kop;
        }
        return adabegiKop(a.left, n-1,kop)+adabegiKop(a.right, n-1,kop);
    }
}
