//public class testcompte{
   // public static void main(String[] args){
        //compte c1=new compte();
        //compte c2=new compte();
        //c1.depose(500);
        //c2.depose(1000);
        //c2.retire(10);
        //c1.virevers(75,c2);
        //c1.affiche();
        //c2.affiche();

import Testcompte.Compte;// }
Compte[] comptes = new Compte[10];

for (int i = 0; i < comptes.length; i++) {
    comptes[i] = new Compte();
    comptes[i].depose(200 + 100 * i);
}

        for (int i = 0; i < comptes.length; i++) {
            for (int j = 0; j < comptes.length; j++) {
                comptes[i].virevers(20, comptes[j]);
    }
            }

            for (int i = 0; i < comptes.length; i++) {
                System.out.println("Compte " + i + " :");
                comptes[i].affiche();
}
