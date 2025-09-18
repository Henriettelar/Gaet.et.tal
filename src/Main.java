import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Velkommen til Gæt et tal spillet!");
        play();

        playAgain();
        System.out.println();
        System.out.println("Tak fordi du spillede. Håber vi ses igen!");
        }


    //Start af spil
    public static void play() {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Vælg en sværhedsgrad");
        System.out.println("1. Let (1-10)");
        System.out.println("2. Mellem (1-50)");
        System.out.println("3. Svær (1-100)");
        int option = input.nextInt();

        int max = difficulty(option);
        int no = rand.nextInt(max+1);
        int guess = 0;
        int tries = 0;

        System.out.println("Jeg tænker på et tal mellem 1 og " + max);

        while (guess != no) {
            guess = input.nextInt();
            tries++;
            checkGuess(guess, no);
        }
        System.out.println("Tillykke! Du har gættet tallet på " + tries + " forsøg!");
    }

    //Sværhedsgrad
    public static int difficulty(int a){
        if (a == 1) {
            return 10;
        } else if (a == 2) {
            return 50;
        } else {
            return 100;
        }
    }

    //Kontrol af gæt
    public static void checkGuess(int guess, int target) {
            if (guess > target) {
                System.out.println("Dit gæt er for højt. Prøv igen!");
            } else if (guess < target) {
                System.out.println("Dit gæt er for lavt. Prøv igen!");
            }
    }

    //Spil igen
    public static void playAgain() {
        Scanner input = new Scanner(System.in);

        String question = "ja";


        while (question.equals("ja")) {
            System.out.println();
            System.out.println("Vil du spille igen? (ja/nej): ");
            question = input.nextLine().trim().toLowerCase();

            switch (question) {
                case "ja":
                    play();
                    break;

                case "nej":
                    break;

                default:
                    System.out.println("Ugyldigt input. Spillet slutter");
                    break;
            }

        }



    }
}


