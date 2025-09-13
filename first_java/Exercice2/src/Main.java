//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Veillez entrer un nombre: ");
        int nb1 = scanner.nextInt();

        System.out.println("Encore: ");
        int nb2 = scanner.nextInt();

        verificat run = new verificat();
        run.verification(nb1,nb2);



        }
}

