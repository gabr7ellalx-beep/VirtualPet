package activities;

// parent class for everything the pet could possible do (dress up, feed etc)
// abstract = we never make a plain Activity, only the specific ones
import java.util.Scanner;
import model.Pet;

// abstract because we never make just a plain Activity - only DressUp/Feed/Quiz/QuizBoard and they each have/do their own doActivity
// the stuff they all have (name, xp, pickOption) is kept here so i only had to write it once
public abstract class Activity {

    // *OOP* private so other classes cant change these directly, they have to use the getters (encapsulation)
    private String name;     // what the activity is called - for example "Dress up"
    private int xpReward;    // how much xp the pet gets for doing the task

    // A constructor - the child classes will call this with super(...)
    public Activity(String name, int xpReward) {
        this.name = name;
        this.xpReward = xpReward;
    }

    // getters - so other classes can read/access the private fields
    public String getName() {
        return name;
    }

    public int getXpReward() {
        return xpReward;
    }

    // shows a list of options and keeps asking till they pick a real number, then gives that number back
    // protected = so only Activity and the other classes that extend it can use it but the rest of the game cant
    // its in the parent so they all share it, instead of copy pasting the same checking loop into every one
    protected int pickOption(Scanner scanner, String question, String[] options) {
        System.out.println(question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }

        int choice = 0;
        while (choice == 0) {
            System.out.print("Enter 1-" + options.length + ": ");
            String answer = scanner.nextLine();

            // try to turn the text into a number - if its not a number java throws an exception and we catch it
            try {
                int number = Integer.parseInt(answer.trim());

                // a number is not enough, it also has to be on the list
                if (number >= 1 && number <= options.length) {
                    choice = number;
                } else {
                    System.out.println("Oops, '" + answer + "' isn't an option.");
                }
            } catch (NumberFormatException e) {
                // runs if the answer wasnt a whole number at all (letters, 2.5, nothing typed, a huge number)
                System.out.println("Oops, '" + answer + "' isn't an option.");
            }
        }
        return choice;
    }
 
    // *OOP* abstract method = no code here, every child has to write its own version (this is what makes the polymorphism work)
    // every activity has to write its own version of this
    public abstract void doActivity(Pet pet);
}
