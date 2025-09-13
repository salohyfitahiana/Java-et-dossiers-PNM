import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Veulliez ajouter un nombre de vos choix: ");
        int nb = scanner.nextInt();

        Parite fonction = new Parite();
        fonction.pair(nb);
        }
    }
