package activities;

import java.util.Scanner;
import model.Pet;

// *OOP* inheritance - Quiz is an Activity so it gets the name, xp and pickOption from Activity
// Quiz activity - asks questions to the user and the xp depends on how many they get right
public class Quiz extends Activity {

    private Scanner scanner; // for reading the players answers when they input it
    // the questions/the answers for each one/the number of the right answer
    // all in the same order so questions[0] goes with options[0] and correctAnswers[0]
    private String[] questions = {
        "What does a cat say?", "Which of these is a fruit?", "How many legs does a spider have?", "What colour do you get from mixing red and white? ", "Which animal is famous for building dams?"
    };

    private String[][] options = {
        {"Woof", "Moo", "Meow"},
        {"Strawberry", "Carrot", "Potato"},
        {"6", "8", "10"},
        {"Green", "Purple", "Pink"},
        {"Otter", "Beaver", "Badger"}
    };
    private int[] correctAnswers = {3, 1, 2, 3, 2};

    public Quiz(Scanner scanner) {
        super("Quiz", 50);   // 50 = the most xp you can get (full marks)
        this.scanner = scanner;
    }

    // our version of doActivity from activity to it quiz
    @Override
    public void doActivity(Pet pet) {
        int score = 0;   // counts how many they get right

        // ask each question using the pickOption method from activity
        for (int i = 0; i < questions.length; i++) {
            int answer = pickOption(scanner, "Question " + (i + 1) + ": " + questions[i], options[i]);

            if (answer == correctAnswers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                // making sure to minus 1 because they pick 1-3 but the array starts at 0
                System.out.println("Not quite, the answer was " + options[i][correctAnswers[i] - 1] + ".");
            }
        }
        System.out.println("You got " + score + " out of " + questions.length + "!");

        int xpEarned;
        if (score == questions.length) {
            xpEarned = getXpReward();   // full marks gets the full 50
        } else if (score >= 4) {
            xpEarned = 35;
        } else if (score >= 2) {
            xpEarned = 25;
        } else if (score == 1) {
            xpEarned = 10;
        } else {
            xpEarned = 5;   // a little xp for trying
            System.out.println("None right this time, but here's a little XP for trying!");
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
