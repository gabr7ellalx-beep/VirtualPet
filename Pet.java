public class Pet {

    //The three things my pet will remember
    private String name; //text
    private int xp; //integer
    private int level; //integer

    //The constructor will run once when a new pet is made
    //Sets the starting values
    public Pet(String name)
    {
        this.name = name; //name given
        this.xp = 0; //xp starts at 0
        this.level = 1; //starts at level 1
    }

        // Describes the pet as text. Java calls this automatically
    // whenever we print a Pet object.
    public String toString()
    {
        return name + " - Level " + level + " (" + xp + " XP)";
    }
}
