package test;
// tests for the Pet class - one testing method for each thing we want to check

import model.Pet;

public class PetTest {

    static int passed = 0;   // seeing how many checks passed
    static int failed = 0;   // seeinhow many checks failed

    // prints either PASS or FAIL for one check and keeps a count
    static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("  PASS: " + description);
        } else {
            failed++;
            System.out.println("  FAIL: " + description);
        }
    }

    // TC-001: a brand new pet should start at level 1 with 0 xp
    static void testNewPet() {
        System.out.println("TC-001 new pet starts at level 1 with 0 xp");
        Pet pet = new Pet("Mochi");   // make a pet to test
        check("level is 1", pet.getLevel() == 1);
        check("xp is 0", pet.getXp() == 0);
    }

    // TC-002: a small amount of xp shouldn't level the pet up
    static void testSmallXp() {
        System.out.println("TC-002 adding 20 xp doesn't level up");
        Pet pet = new Pet("Mochi");
        boolean leveledUp = pet.addXp(20);
        check("xp is 20", pet.getXp() == 20);
        check("level is still 1", pet.getLevel() == 1);
        check("addXp says false", !leveledUp);   // ! = not, so this passes when it returned false
    }

// TC-003: 99 is just below the boundary so still no level up
    static void testJustBelowLevelUp() {
        System.out.println("TC-003 adding 99 xp doesn't level up");
        Pet pet = new Pet("Mochi");
        boolean leveledUp = pet.addXp(99);
        check("xp is 99", pet.getXp() == 99);
        check("level is still 1", pet.getLevel() == 1);
        check("addXp says false", !leveledUp);
    }

// TC-004: exactly 100 is on the boundary so it should level up
    static void testExactlyLevelUp() {
        System.out.println("TC-004 adding 100 xp levels up");
        Pet pet = new Pet("Mochi");
        boolean leveledUp = pet.addXp(100);
        check("level is 2", pet.getLevel() == 2);
        check("xp is back to 0", pet.getXp() == 0);
        check("addXp says true", leveledUp);
    }

// TC-005: 101 is just above the boundary so it levels up and keeps 1 xp
    static void testJustAboveLevelUp() {
        System.out.println("TC-005 adding 101 xp levels up and keeps 1 xp");
        Pet pet = new Pet("Mochi");
        boolean leveledUp = pet.addXp(101);
        check("level is 2", pet.getLevel() == 2);
        check("xp is 1", pet.getXp() == 1);
        check("addXp says true", leveledUp);
    }

    // TC-006 big xp gain - 250 xp should be level 3 with 50 xp left over
    private static void testBigXpGain() {
        System.out.println("TC-006 adding 250 xp levels up twice and keeps 50 xp");
        Pet pet = new Pet("Test");
        pet.addXp(250);
        check("level is 3", pet.getLevel() == 3);
        check("xp is 50", pet.getXp() == 50);
    }

    // runs every test then prints the total
    public static void main(String[] args) {
        testNewPet();
        testSmallXp();
        testJustBelowLevelUp();
        testExactlyLevelUp();
        testJustAboveLevelUp();
        testBigXpGain();

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }

}
