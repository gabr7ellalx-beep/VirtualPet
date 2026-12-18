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
        printLine("3) Quiz");
        printLine("4) Level roadmap");
        printLine("5) Quit");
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

    // shows the level roadmap - which outfits are unlocked and what they can unlock next
    public static void showRoadmap(Pet pet, String[] outfits, int[] outfitLevels) {
        System.out.println();
        printBorder();
        printLine("      LEVEL ROADMAP");
        printBorder();
        printLine("Your pet is level " + pet.getLevel());
        printBorder();

        // go through every outfit and tick it if the pet is at a high enough level
        int nextLevel = 0;   // 0 means they have nothing else left to unlock
        for (int i = 0; i < outfits.length; i++) {
            if (pet.getLevel() >= outfitLevels[i]) {
                printLine("[x] Lv " + outfitLevels[i] + ": " + outfits[i]);
            } else {
                printLine("[ ] Lv " + outfitLevels[i] + ": " + outfits[i]);
                // keep the lowest locked level, thats the next one they unlock
                if (nextLevel == 0 || outfitLevels[i] < nextLevel) {
                    nextLevel = outfitLevels[i];
                }
            }
        }
        printBorder();

        if (nextLevel == 0) {
            printLine("Everything is unlocked!");
        } else {
            // each level is 100 xp so work out how much xp is left till the next unlock
            int xpToGo = (nextLevel - pet.getLevel()) * 100 - pet.getXp();
            printLine("Next unlock: level " + nextLevel);
            printLine(xpToGo + " XP to go");
        }
        printBorder();
    }

    // draws the quiz board - categories along the top, points underneath, used squares show as --
    public static void showQuizBoard(String[] categories, int[] values, boolean[][] used) {
        System.out.println();
        printBorder();
        printLine("QUIZ BOARD");
        printBorder();

        // top row = the categories
        String header = "";
        for (int c = 0; c < categories.length; c++) {
            header = header + pad(categories[c], 10);
        }
        printLine(header);

        // one row for each points value
        for (int v = 0; v < values.length; v++) {
            String row = "";
            for (int c = 0; c < categories.length; c++) {
                if (used[c][v]) {
                    row = row + pad("--", 10);
                } else {
                    row = row + pad("" + values[v], 10);
                }
            }
            printLine(row);
        }
        printBorder();
    }

    // adds spaces on the end till the text is the width we want so the columns line up
    private static String pad(String text, int width) {
        while (text.length() < width) {
            text = text + " ";
        }
        return text;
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