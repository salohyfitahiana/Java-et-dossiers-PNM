public class CompteEpargne extends CompteBancaire{
    private double tauxInteret;


    public CompteEpargne(String numeroCompte, double solde) {
        super(numeroCompte, solde);
    }

    public CompteEpargne(String numeroCompte, double solde, double tauxInteret) {
        super(numeroCompte, solde);
        this.tauxInteret = tauxInteret;
    }

    void calculerInteret(){
        double interet = getSolde() * tauxInteret/100;
        deposer(interet);
        System.out.println(interet);
    }

}
