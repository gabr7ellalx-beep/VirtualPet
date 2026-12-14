
public class Pet {

    //The three things my pet will remember
    private String name; //text
    private int xp; //integer
    private int level; //integer

    //The constructor will run once when a new pet is made
    //Sets the starting values
    // a constructor(a special type of method)
    public Pet(String name) {
    
        this.name = name; //name given
        this.xp = 0; //xp starts at 0
        this.level = 1; //starts at level 1
    }

    // Describes the pet as text. Java calls this automatically
    // whenever we print a Pet object.
    public String toString() {
        return name + " - Level " + level + " (" + xp + " XP)";

    }

    // adds xp to the pet and levels it up when it gets to 100
    public void addXp(int amount) {
        this.xp = this.xp + amount;

        // if the xp is more than 100 or equal , level up and keep the extra xp as part of the next level
        if (this.xp >= 100) {
            this.level = this.level + 1;
            this.xp = this.xp - 100;
        }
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
