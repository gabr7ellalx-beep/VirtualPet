
import java.util.Scanner;

public class PetGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String playerName = scanner.nextLine();

        System.out.println("Hello, welcome " + playerName + "!");
        String petName = choosePetName(scanner); 

        Pet myPet = new Pet(petName);
        System.out.println("Meet your new pet: " + myPet);

        Activity dressUp = new DressUp(scanner);   // an activity variable holding a DressUp
        Activity feed = new Feed(scanner);   // another Activity variable this time holding a Feed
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
    //asks how the player wants to name their pet and returns it bck
    private static String choosePetName(Scanner scanner) {
    // the name the user can pick from if they want a random name
    String[] randomNames = {"Mochi", "Biscuit", "Pickles", "Cupboard", "Nibbles",  "Nuggetron", "Beans", "Pudding", "Bali", "Gavin", "Yorky", "Krispy"};

    // keep on asking till they pick either valid options(1 or 2)
    String nameOption;
    do {
        System.out.println("How would you like to name your pet?");
        System.out.println("1) Type my own name");
        System.out.println("2) Generate a random name");
        System.out.print("Enter 1-2: ");
        nameOption = scanner.nextLine();

        // tell them if its not 1 or 2
        if (!(nameOption.equals("1") || nameOption.equals("2"))) {
            System.out.println("Oops, sorry '" + nameOption + "' isn't an option.");
}
    } while (!(nameOption.equals("1") || nameOption.equals("2")));

    // option 1 = typing their name themselves
    if (nameOption.equals("1")){
        System.out.println("What would you like to name your pet?");
        return scanner.nextLine(); //returns the name back that the user typed
    }
    // option 2 = If they want a random name generated
    String chosenName;
    String answer;
    do {
        // random number for the array position - same idea as Math.random() in the slides
        int randomIndex = (int)(Math.random() * randomNames.length);
        chosenName = randomNames[randomIndex];
        System.out.println("How about " + chosenName + "?");

        // Keep prompting till they say(type) yes or no
        do {
            System.out.println("Are you happy with this name? Please type [YES/NO] to confirm: ");
            answer = scanner.nextLine();
        } while (!(answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("no"))); // equalsIgnoreCase = capitals dont matter
     } while (answer.equalsIgnoreCase("no"));   // no = pick another one

     return chosenName; // yes = return the name back to the mainy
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
