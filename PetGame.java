
import java.util.Scanner;

public class PetGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String playerName = scanner.nextLine();

        System.out.println("Hello, welcome " + playerName + "! What would you like to name your pet?");
        String petName = scanner.nextLine();

        Pet myPet = new Pet(petName);
        System.out.println("Meet your new pet: " + myPet);

        Activity dressUp = new DressUp(scanner);   // an activity variable holding a DressUp
        Activity feed = new Feed(scanner);   // another Activity variable, this time holding a Feed
        // menu loop keeps going until the user picks 4
        int choice;
        do {
            showMenu();
            choice = getChoice(scanner);

            // switch = do something different for each number
            switch (choice) {
                case 1:
                    dressUp.doActivity(myPet);   // DressUp runs its own outfit code
                    break;
                case 2:
                    feed.doActivity(myPet);   // Feed runs its own snack code
                    break;
                case 3:
                    System.out.println(myPet); // shows name, level and xp
                    System.out.println(myPet.getProgressBar());   // the bar
                    break;
                case 4:
                    System.out.println("Bye " + playerName + "!");   // exit message
                    break;
            }
        } while (choice != 4);

        scanner.close();
    }

    // just prints the menu so main doesnt get messy
    //a method
    private static void showMenu() {
        System.out.println();
        System.out.println("What do you want to do?");
        System.out.println("1) Dress up");
        System.out.println("2) Feed");
        System.out.println("3) Check progress");
        System.out.println("4) Quit");
    }

    // keeps asking till they type 1-4, then turns it into a number
    // a method
    private static int getChoice(Scanner scanner) {
        String answer;
        boolean valid;
        do {
            System.out.print("Enter 1-4: ");
            answer = scanner.nextLine();   // text first so abc cant crash it

            // work out if the answer is ok and save it
            valid = answer.equals("1") || answer.equals("2") || answer.equals("3") || answer.equals("4");

            //if input is not valid tell the user why
            if (!valid) {
                System.out.println("Oops, sorry " + "'" + answer + "'" + " isn't an option. Please pick a number from the displayed menu :");
            }
        } while (!valid); //keep asking until they give a valid number input displayed in the menu

        return Integer.parseInt(answer);   // converting the string type to an integer and returning itnow that we know it's 1-4
    }
}
