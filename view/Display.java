package view;
// ONLY for how the display looks so the PetGame file doesnt get messy

import model.Pet;

public class Display {

    // static = you call it on the class itself, no new Display() needed (same as showMenu)
    public static void showBanner() {
        System.out.println("==================================");
        System.out.println("           LITTLE DAYS");
        System.out.println("==================================");
    }

    // shows the pets name, level and xp bar in a box above the menu
    public static void showStatus(Pet pet) {
        System.out.println();
        printBorder();
        printLine("" + pet);                 // name, level and xp from toString
        printLine(pet.getProgressBar());     // the # bar
        printBorder();
    }

    // the menu in a box - moved here from PetGame
    public static void showMenu() {
        System.out.println();
        printBorder();
        printLine("What do you want to do?");
        printBorder();
        printLine("1) Dress up");
        printLine("2) Feed");
        printLine("3) Memory game (coming soon)");
        printLine("4) Quit");
        printBorder();
    }

    // little error box for the memory game that isnt built yet
    public static void showComingSoon() {
        System.out.println();
        printBorder();
        printLine("   (x_x)  Uh oh!");
        printLine("Memory game is coming soon.");
        printLine("Pick something else for now!");
        printBorder();
    }


    // the top and bottom line of a box
    private static void printBorder() {
        System.out.println("+--------------------------------+");
    }

    // prints one line inside the box
    private static void printLine(String text) {
        String line = "|  " + text;

        // keep adding spaces till the line is long enough, so the right side lines up
        while (line.length() < 33) {
            line = line + " ";
        }

        line = line + "|";   // close the box
        System.out.println(line);
    }
}