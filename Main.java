import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Game game = new Game(10);
        Scanner scanner = new Scanner(System.in);

        while (game.getStatus().equals("IN_PROGRESS")) {

            System.out.print("Ingresa un numero de 4 digitos: ");
            String guess = scanner.nextLine();

            try {
                Result result = game.makeAttempt(guess);
                System.out.println("Picas: " + result.getPicas());
                System.out.println("Fijas: " + result.getFijas());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Estado final: " + game.getStatus());
        scanner.close();
    }
}