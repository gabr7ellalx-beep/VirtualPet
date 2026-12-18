package activities;

import java.util.Scanner;
import model.Pet;

// *OOP* inheritance - Feed is an Activity so it gets the name, xp and pickOption from Activity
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
        // pickOption is the shared method in Activity - shows the snacks, checks the answer and gives back the number they picked
        int choice = pickOption(scanner, "What snack do you want to give your pet?", snacks);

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
