// tests for the Pet class - one testing method for each thing we want to check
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

    // runs every test then prints the total
    public static void main(String[] args) {
        testNewPet();

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }
}
    


