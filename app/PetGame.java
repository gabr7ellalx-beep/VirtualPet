package app;

import activities.Activity;
import activities.DressUp;
import activities.Feed;
import activities.Quiz;
import activities.QuizBoard;
import java.util.Scanner;
import model.Pet;
import view.Display;

// app = starts the game
// model = the pet + xp rules
// activities = the things you can do
// view = the way it looks
// test = PetTest
// split it up so changing how it looks doesnt mess with the game rules
public class PetGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Display.showBanner(); //running and adding the banner from Display.java
        System.out.println("Please enter your name: ");
        String playerName = scanner.nextLine();

        System.out.println("Hello, welcome " + playerName + "!");
        String petName = choosePetName(scanner);

        Pet myPet = new Pet(petName);
        System.out.println("Meet your new pet: " + myPet);

        // *OOP* polymorphism - feed, quiz and quizBoard are all Activity variables but doActivity does something different for each one
        DressUp dressUp = new DressUp(scanner);   // DressUp type (not Activity) so the roadmap can use its outfit getters
        Activity feed = new Feed(scanner);   // another Activity variable this time holding a Feed
        Activity quiz = new Quiz(scanner);   // one holding a Quiz
        Activity quizBoard = new QuizBoard(scanner);   // the jeopardy style one

        // menu loop keeps going until the user picks 5
        int choice;
        do {
            Display.showStatus(myPet); // Show the pet's status before displaying the menu
            Display.showMenu(); // menu now lives in display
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
                    // two types of quizzes to pick from - both are Activity so can call doActivity on either of them
                    System.out.println("Which quiz do you want to play?");
                    System.out.println("1) Quick quiz");
                    System.out.println("2) Quiz board - *Jeopardy inspired :)*");
                    int quizChoice = askForNumber(scanner, 2);
                    if (quizChoice == 1) {
                        quiz.doActivity(myPet);
                    } else {
                        quizBoard.doActivity(myPet);
                    }
                    break;
                case 4:
                    // the roadmap needs the outfits and the level each one would unlock at so we get them from dressUp
                    Display.showRoadmap(myPet, dressUp.getOutfits(), dressUp.getOutfitLevels());
                    break;
                case 5:
                    System.out.println("Bye " + playerName + "!");   // exit message
                    break;
            }
        } while (choice != 5);

        scanner.close();
    }

    //asks how the player wants to name their pet and returns it back
    private static String choosePetName(Scanner scanner) {
        // the name the user can pick from if they want a random name
        String[] randomNames = {"Mochi", "Biscuit", "Pickles", "Cupboard", "Nibbles", "Nuggetron", "Beans", "Pudding", "Bali", "Gavin", "Yorky", "Krispy"};

        // keep on asking till they pick either valid options(1 or 2 or 3)
        String nameOption;
        do {
            System.out.println(); //gap
            System.out.println("How would you like to name your pet?");
            System.out.println("1) Type my own name");
            System.out.println("2) Generate a random name");
            System.out.println("3) Pick a name from a category");
            System.out.print("Enter 1-3: ");
            nameOption = scanner.nextLine();

            // tell them if its not 1 or 2 or 3
            if (!(nameOption.equals("1") || nameOption.equals("2") || nameOption.equals("3"))) {
                System.out.println("Oops, sorry '" + nameOption + "' isn't an option.");
            }
        } while (!(nameOption.equals("1") || nameOption.equals("2") || nameOption.equals("3")));

        // option 1 = typing their name themselves
        if (nameOption.equals("1")) {
            String typedName;
            // keep asking if they just press enter or only type spaces, trim() cuts the spaces off
            do {
                System.out.println("What would you like to name your pet?");
                typedName = scanner.nextLine();
                if (typedName.trim().isEmpty()) {
                    System.out.println("Oops, your pet needs a name!");
                }
            } while (typedName.trim().isEmpty());
            return typedName;   // returns the name back that the user typed
        }

        // option 3 = If they want to pick a name from a category
        if (nameOption.equals("3")) {
            return pickFromCategory(scanner);
        }
        // option 2 = If they want a random "normal" name generated for them
        String chosenName;
        String answer;
        do {
            // random number for the array position - same idea as Math.random() in the slides
            int randomIndex = (int) (Math.random() * randomNames.length);
            chosenName = randomNames[randomIndex];
            System.out.println("How about " + chosenName + "?");

            // Keep prompting till they say(type) yes or no
            do {
                System.out.println("Are you happy with this name? Please type [YES/NO] to confirm: ");
                answer = scanner.nextLine();
            } while (!(answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("no"))); // equalsIgnoreCase = capitals dont matter
        } while (answer.equalsIgnoreCase("no"));   // no = pick another one

        return chosenName; // yes = return the name back to the main

    }

    //asks till they type a whole number from 1 to max, then gives it back
    private static int askForNumber(Scanner scanner, int max) {
        int number = 0;
        while (number == 0) {
            System.out.print("Enter 1-" + max + ": ");
            String answer = scanner.nextLine();

            // check the answer against every number that's allowed
            for (int i = 1; i <= max; i++) {
                if (answer.equals("" + i)) {   // "" + i turns the number into text
                    number = i;
                }
            }
            if (number == 0) {
                System.out.println("Oops, sorry '" + answer + "' isn't an option.");
            }
        }

        return number;

    }

    // the user picks a category then can pick a name from it and then the name gets sent back
    private static String pickFromCategory(Scanner scanner) {
        // the category titles - same order as the rows in categoryNames
        String[] categories = {"Kids' favourites", "Superheroes", "TV legends", "Movie icons", "Football stars",
            "Snack attack", "Cosy vibes", "Space cadets", "Chaos goblins"};

        // 2D array = a list of lists - one row of names for each category - kind of like "Along the corridor,up the stairs"
        //list has to be declared first before it can be used in the code below
        String[][] categoryNames = {
            {"Bluey", "Peppa", "Elmo", "Paddington", "Woody"},
            {"Batman", "Superman", "Spiderman", "Thor", "Hulk"},
            {"Homer", "Tyrion", "Chandler", "Eleven", "Sheldon"},
            {"Shrek", "Simba", "Yoda", "Gandalf", "Jack Sparrow"},
            {"Rooney", "Ronaldo", "Messi", "Haaland", "Beckham"},
            {"Waffles", "Noodle", "Pickle", "Cupcake", "Nugget"},
            {"Cocoa", "Marshmallow", "Toast", "Latte", "Blanket"},
            {"Comet", "Nebula", "Stardust", "Orbit", "Zoomie"},
            {"Cupboard", "Nuggetron", "Gavin", "Krispy", "Yorky"}
        };

        // show them categories and let them pick one
        System.out.println("Pick a category:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ") " + categories[i]);
        }
        int categoryChoice = askForNumber(scanner, categories.length);

        // minus 1 because arrays start at 0 - grabs the right row
        String[] chosenList = categoryNames[categoryChoice - 1];

        // show the possible names available in that category and let them pick one
        System.out.println("Pick a name from " + categories[categoryChoice - 1] + ":");
        for (int i = 0; i < chosenList.length; i++) {
            System.out.println((i + 1) + ") " + chosenList[i]);
        }
        int nameChoice = askForNumber(scanner, chosenList.length);

        return chosenList[nameChoice - 1];
    }

    // keeps asking till they type 1-5, then turns it into a number
    // a method
    private static int getChoice(Scanner scanner) {
        String answer;
        boolean valid;
        do {
            System.out.print("Enter 1-5: ");
            answer = scanner.nextLine();   // text first so abc cant crash it

            // work out if the answer is ok and save it
            valid = answer.equals("1") || answer.equals("2") || answer.equals("3") || answer.equals("4") || answer.equals("5");

            //if input is not valid tell the user why
            if (!valid) {
                System.out.println("Oops, sorry " + "'" + answer + "'" + " isn't an option. Please pick a number from the displayed menu :");
            }
        } while (!valid); //keep asking until they give a valid number input displayed in the menu

        return Integer.parseInt(answer);   // converting the string type to an integer and returning it now that we know it's 1-5
    }
}
