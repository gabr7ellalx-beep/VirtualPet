package activities;

// parent class for everything the pet could possible do (dress up, feed etc)
// abstract = we never make a plain Activity, only the specific ones

import model.Pet;

public abstract class Activity {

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

    // every activity has to write its own version of this
    public abstract void doActivity(Pet pet);
}
