public class CompteBancaire {
    private String numeroCompte;
    private double solde;

    public CompteBancaire(String numeroCompte, double solde) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
    }

    public double getSolde() {
        return solde;
    }

    void deposer(double valeur){
        solde = solde + valeur;
        System.out.println(valeur + " est ajouter avec succè dans votre compte" );
    }
    void retirer(double valeur){
        if(valeur >0 && valeur<= solde){
            solde = solde - valeur;
            System.out.println(valeur + " est retiré avec succé dans votre compte");
        }
        else{
            System.out.println("Votre solde est un insufisant pour retirer"+valeur);
        }
    }
    void afficherSolde(){
        System.out.println("Votre solde est de "+ solde);
    }
}
