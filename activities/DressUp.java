package activities;
import java.util.Scanner;
import model.Pet;

// dress up activity the pet can put on an outfit and get xp to level up the progress bar
public class DressUp extends Activity {

    private Scanner scanner;   // used to ask the player/user which outfit they want their pet to wear
    
    
    private String[] outfits = {"Pink bow", "Tiny hat", "Cosy scarf", "Sunglasses", "Sweater","Little Cape", "Golden Crown", "Party Hat", "Sparkly cap","Tiny Backpack", "Flower Crown"};   // Current outfits to pick from(will change into categories)
    private int[] outfitLevels = {1,1,1,1,2,2,3,3,4,4,5}; //the level needed to unlock each outfit choice

    public DressUp(Scanner scanner) {
        super("Dress up", 20);   // sends the name and xp reward up to the activity
        this.scanner = scanner;
    }

    // getters so the level roadmap  can see the outfits
    public String[] getOutfits() {
        return outfits;
    }

    public int[] getOutfitLevels() {
        return outfitLevels;
    }

    // our own version of the doActivity rule from Activity
    @Override
    public void doActivity(Pet pet) {
        //count how many outfits the pet/user has unlocked - need to know how many first as the array has a fixed size(static, isnt dynamic)
        int outfitsUnlockedCount = 0;
        for (int i = 0; i < outfits.length; i++){
            if (pet.getLevel() >= outfitLevels[i]){
                outfitsUnlockedCount++;
            }
        }
        // a smaller array for just the unlocked outfits 
        String[] unlockedOutfits = new String[outfitsUnlockedCount];
        int spot = 0; // keeps track of where the next ourfit goes in the new array
        for (int i = 0; i < outfits.length; i++){

            if (pet.getLevel() >= outfitLevels[i]) {
                unlockedOutfits[spot] = outfits[i];
                spot++;
            }
        }

        // letting the player know if there are still locked outfits for them to work towards as they play
        int outfitsLockedCount = outfits.length - outfitsUnlockedCount;
        if (outfitsLockedCount > 0) {
            System.out.println("ps: level up to unlock more outfit choices!");
        }


        // pickOption is the shared method in Activity - shows the unlocked outfits, checks the answer and gives back the number they picked
        int choice = pickOption(scanner, "Pick an outfit:", unlockedOutfits);

        // unlcokedOutfits[choice - 1] - gets the chosen outfit from the array(minus 1 because arrays start at 0)
        System.out.println("Your pet puts on the " + unlockedOutfits[choice - 1] + "! +" + getXpReward() + " XP");

        // give the pet its xp to level up the progress bar and find out if it levelled up
        boolean leveledUp = pet.addXp(getXpReward());
        if (leveledUp) {
            System.out.println("Level up! " + pet);
        }
        System.out.println(pet.getProgressBar()); //show the progress bar after every outfit
    }
}