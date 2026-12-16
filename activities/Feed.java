package activities;
import java.util.Scanner;
import model.Pet;

// feeding activity the pet picks a snack and gets xp
public class Feed extends Activity {

    private Scanner scanner;   // used to ask the player which snack they want to give the pet
    private String[] snacks = {"Strawberry", "Cupcake", "Cup of tea"};   // snacks to pick from

    public Feed(Scanner scanner) {
        super("Feed", 15);   // sends the name and xp reward up to activity
        this.scanner = scanner;
    }

    // our own version of the doActivity rule from Activity
    @Override
    public void doActivity(Pet pet) {
        // show every snack using a loop(similar to dress up)
        System.out.println("What snack do you want to give your pet?");
        for (int i = 0; i < snacks.length; i++) {
            System.out.println((i + 1) + ") " + snacks[i]);
        }

        // keep asking until they pick a real snack number
        int choice = 0;
        while (choice == 0) {
            System.out.print("Enter 1-" + snacks.length + ": ");
            String answer = scanner.nextLine();

            // check the answer against every valid number
            for (int i = 1; i <= snacks.length; i++) {
                if (answer.equals("" + i)) {   // "" + i turns the number into text
                    choice = i;
                }
            }

            if (choice == 0) {
                System.out.println("Oops, '" + answer + "' isn't an option.");
            }
        }

        // snacks[choice - 1] gets the chosen snack (minus 1 because arrays start at 0)
        System.out.println("Your pet munches the " + snacks[choice - 1] + "! Yum! +" + getXpReward() + " XP");

        // give the pet its xp and find out if it levelled up
        boolean leveledUp = pet.addXp(getXpReward());
        if (leveledUp) {
            System.out.println("Level up! " + pet);
        }
        System.out.println(pet.getProgressBar());   // show the bar after every snack
    }
}