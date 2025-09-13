package entity;

public class CompteBancaire {

    public CompteBancaire(){
    }

    //setters izany hoe rehefa private ny attribut  setter no mmpiseho azy
    // public void SetNumcompte(String num){
    //   this.numCopmte=num;
    // }
    //attribut

    public String numCopmte;
    public String titulaire;
    public double solde;
    //methode
    public void  Affichersolde (){
        System.out.println("le solde est" +solde);
    }
}
