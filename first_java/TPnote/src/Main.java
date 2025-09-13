//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //creer un compte bancaire et un compte epargne
        CompteEpargne compte2 = new CompteEpargne("2", 2000, 5);
        CompteBancaire compte1 = new CompteBancaire("1", 1000);
        //Opérations
        compte1.deposer(500);
        compte1.retirer(200);
        compte2.deposer(1000);
        compte2.calculerInteret();

         //Afficher le solde de chaque compte
        compte2.afficherSolde();
        compte1.afficherSolde();
    }
}