class compte{
    int s=0;
    String titulaire;
    compte(String nomTitulaire){

        titulaire = nomTitulaire;
    }
    void depose(int m){
        s=s+m;
    }
    void retire(int m){
        s=s-m;
    }
    void virevers(int m,compte d){
        this.retire(m);
        d.depose(m);
    }
    void affiche(){
        System.out.println("titulare:"+titulaire+"solde:"+s);
    }
}