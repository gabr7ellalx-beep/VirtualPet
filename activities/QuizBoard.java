package activities;
import java.util.Scanner;
import model.Pet;
import view.Display;

// *OOP* inheritance - QuizBoard is an Activity so it gets the name, xp and pickOption from Activity
// quiz board game - jeopardy inspired, pick a category and how many points(xp) you want then answer the question
public class QuizBoard extends Activity {

    private Scanner scanner;   // for reading the players/users answers

    private String[] categories = {"Pets", "Food", "Fun", "Sports"};   // the columns on the board (needs to be under 8 letters)
    private int[] values = {10, 30, 50};   // xp for each row - harder = the more xp
    private String[] valueNames = {"Easy - 10 XP", "Medium - 30 XP", "Hard - 50 XP"};   // for showing the choices

    // true = that square has been used already. [category][points row]
    private boolean[][] used = new boolean[4][3];

    // 12 questions, 3 for each category (easy, medium, hard)
    // question number = category * 3 + points row, e.g. Food + Medium = 1 * 3 + 1 = 4
    private String[] questions = {
        "What does a cat say?",                                // Pets easy
        "Which animal is famous for building dams?",           // Pets medium
        "What is a group of cats called?",                     // Pets hard
        "Which of these is a fruit?",                          // Food easy
        "Which country is pizza originally from?",             // Food medium
        "Which spice comes from the crocus flower?",           // Food hard
        "What colour do you get from mixing red and white?",   // Fun easy
        "How many legs does a spider have?",                   // Fun medium
        "How many hearts does an octopus have?",               // Fun hard
        "How many players are on the pitch for one football team?",   // Sports easy
        "How many rings are on the Olympic flag?",             // Sports medium
        "In tennis, what is a score of zero called?"           // Sports hard
    };
    private String[][] options = {
        {"Woof", "Moo", "Meow"},
        {"Otter", "Beaver", "Badger"},
        {"A clowder", "A pack", "A herd"},
        {"Carrot", "Potato", "Strawberry"},
        {"France", "Italy", "Spain"},
        {"Paprika", "Turmeric", "Saffron"},
        {"Green", "Purple", "Pink"},
        {"6", "8", "10"},
        {"1", "3", "5"},
        {"9", "11", "13"},
        {"4", "6", "5"},
        {"Love", "Nil", "Zilch"}
    };
    // the number of the right answer for each question asked to user (1-3)
    private int[] correctAnswers = {3, 2, 1, 3, 2, 3, 3, 2, 2, 2, 3, 1};
    
    public QuizBoard(Scanner scanner) {
        super("Quiz board", 50);   // 50 = the most xp you can get from one question
        this.scanner = scanner;
    }

    // Another version of doActivity from Activity
    @Override
    public void doActivity(Pet pet) {
        // if every square has been used then reset the board so it can be played again
        boolean alreadyUsed = true;
        for (int c = 0; c < categories.length; c++) {
            for (int v = 0; v < values.length; v++) {
                if (!used[c][v]) {
                    alreadyUsed = false;
                }
            }
        }
        if (alreadyUsed) {
            for (int c = 0; c < categories.length; c++) {
                for (int v = 0; v < values.length; v++) {
                    used[c][v] = false;
                }
            }
            System.out.println("You cleared the whole board! Here's a fresh one.");
        }

        // keep asking till they pick a square that hasnt been used
        int category;
        int row;
        do {
            Display.showQuizBoard(categories, values, used);
            category = pickOption(scanner, "Pick a category:", categories) - 1;   // minus 1 because arrays start at 0
            row = pickOption(scanner, "Pick your points:", valueNames) - 1;
            if (used[category][row]) {
                System.out.println("That square has already been chosen, please pick another one!");
            }
        } while (used[category][row]);

        used[category][row] = true;   // that square is gone now

        // working out which question goes with the square they picked and ask it to the user
        // one long list of questions instead of a 3D array - category * 3 + row works out which question it is
        int questionNumber = category * 3 + row;
        int answer = pickOption(scanner, questions[questionNumber], options[questionNumber]);

        int xpEarned;
        if (answer == correctAnswers[questionNumber]) {
            xpEarned = values[row];   // right = the points(xp) on the square
            System.out.println("Correct!");
        } else {
            xpEarned = 5;   // the user still earns a little xp for trying
            System.out.println("Not quite, the answer was " + options[questionNumber][correctAnswers[questionNumber] - 1] + ".");
            System.out.println("Here's a little XP for trying.");
        }
        System.out.println("+" + xpEarned + " XP");

        // same as the other activities - add xp and check for a level up
        boolean leveledUp = pet.addXp(xpEarned);
        if (leveledUp) {
            System.out.println("Level up! " + pet);
        }
        System.out.println(pet.getProgressBar());
    }
}