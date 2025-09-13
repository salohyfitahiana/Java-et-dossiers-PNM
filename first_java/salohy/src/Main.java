import entity.CompteBancaire;
public class Main {
    public static void main(String[] args) {
        CompteBancaire compt1=new CompteBancaire();
        compt1.numCopmte="123132";//rehefa private ny attribut
        compt1.titulaire="passerslles";//rhf buplique
        compt1.solde=5.0000;
        compt1.Affichersolde();//rehef publique
    }
}