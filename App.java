import java.util.Scanner;
public class App {  
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Adition summanden = new Adition();
        for (int i = 0; i<5; i++){
            System.out.print("Bitte geben Sie eine Zahl ein: ");
            int eingabe_A = scanner.nextInt();
            System.out.print("Bitte geben Sie noch eine Zahl ein: ");
            int eingabe_B = scanner.nextInt();
            summanden.setSummand_A(eingabe_A);
            summanden.setSummand_B(eingabe_B);
            System.out.println("Ergebnis: " + summanden.berechne());
        }
        
    }
}
