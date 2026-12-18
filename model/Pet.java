package model;

public class Pet {

    // *OOP* private so nothing else can change the xp or level directly, they have to go through addXp (encapsulation)
    // The three things my pet will remember
    private String name; //text
    private int xp; //integer
    private int level; //integer

    // The constructor will run once when a new pet is made
    // Sets the starting values
    // A constructor(a special type of method)
    public Pet(String name) {

        this.name = name; //name given
        this.xp = 0; //xp starts at 0
        this.level = 1; //starts at level 1
    }

    // Describes the pet as text - Java calls this automatically
    // whenever we print a Pet object.
    @Override
    public String toString() {
        return name + " - Level " + level + " (" + xp + " XP)";

    }

        // getters so the tests and the display can read the private fields
    public int getXp() {
        return xp;
    }

    public int getLevel() {
        return level;
    }

    // adds xp to the pet and levels it up as when it gets to 100 and now says whether it levelled up
    public boolean addXp(int amount) {
        boolean leveledUp = false; //starts with "no level up"

        this.xp = this.xp + amount;

        // while the xp is more than 100 or equal, level up and keep the extra xp as part of the next level
        // this was an if before but the 250 xp test (TC-006) failed cos it only levelled up once, changed it to a while
        while (this.xp >= 100) {
            this.level = this.level + 1;
            this.xp = this.xp - 100;
            leveledUp = true; // to remember that it has levelled up
        }

        return leveledUp;
    }

    // makes the format for the xp progress bar so e.g [####------] = 40/100 XP
    public String getProgressBar() {
        String bar = "";

        // 10 spots in the bar, each one is worth 10 xp
        for (int i = 0; i < 10; i++) {
            if (i < this.xp / 10) {
                bar = bar + "#";   // filled spot
            } else {
                bar = bar + "-";   // empty spot
            }
        }

        return "[" + bar + "] " + this.xp + "/100 XP";
    }

}
