package activities;
import java.util.Scanner;
import model.Pet;

// dress up activity the pet can put on an outfit and get xp to level up the progress bar
public class DressUp extends Activity {

    private Scanner scanner;   // used to ask the player/user which outfit they want their pet to wear
    private String[] outfits = {"Pink bow", "Tiny hat", "Cosy scarf"};   // Current outfits to pick from(will change into categories)

    public DressUp(Scanner scanner) {
        super("Dress up", 20);   // sends the name and xp reward up to the activity
        this.scanner = scanner;
    }

    // our own version of the doActivity rule from Activity
    @Override
    public void doActivity(Pet pet) {
        // pickOption is the shared method in Activity - shows the outfits, checks the answer and gives back the number they picked
        int choice = pickOption(scanner, "Pick an outfit:", outfits);

        // outfits[choice - 1] - gets the chosen outfit from the array(minus 1 because arrays start at 0)
        System.out.println("Your pet puts on the " + outfits[choice - 1] + "! +" + getXpReward() + " XP");

        // give the pet its xp to level up the progress bar and find out if it levelled up
        boolean leveledUp = pet.addXp(getXpReward());
        if (leveledUp) {
            System.out.println("Level up! " + pet);
        }
        System.out.println(pet.getProgressBar()); //show the progress bar after every outfit
    }
}