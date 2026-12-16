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
        // show every outfit using a loop
        System.out.println("Pick an outfit:");
        for (int i = 0; i < outfits.length; i++) {
            System.out.println((i + 1) + ") " + outfits[i]);
        }

        // keep asking the player/user until they pick a real outfit number which is on the menu
        int choice = 0;
        while (choice == 0) {
            System.out.print("Enter 1-" + outfits.length + ": ");
            String answer = scanner.nextLine();

            // check the answer against every valid number
            for (int i = 1; i <= outfits.length; i++) {
                if (answer.equals("" + i)) {   // "" + i turns the number into text
                    choice = i;
                }
            }

            if (choice == 0) {
                System.out.println("Oops, '" + answer + "' isn't an option.");
            }
        }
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
