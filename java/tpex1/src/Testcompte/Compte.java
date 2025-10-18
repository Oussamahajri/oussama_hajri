package Testcompte;

public class Compte {
    public class compte {
        int s=0;
        void depose(int m){
            s=s+m;
        }
        void retire(int m){
            s=s-m;
        }
        void virevers(int m, compte d){
            this.retire(m);
            d.depose(m);
        }
        void affiche(){
            System.out.println("solde:"+s);
        }
    }
}
