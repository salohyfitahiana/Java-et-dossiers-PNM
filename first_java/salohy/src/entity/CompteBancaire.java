package entity;

public class CompteBancaire {
    public CompteBancaire(){
    }
    //attribut
    public String numCopmte;
    public String titulaire;
    public double solde;
    //methode
    public void  Affichersolde (){
        System.out.println("le solde est" +solde);
    }
}
