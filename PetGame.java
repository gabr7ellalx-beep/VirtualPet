import java.util.Scanner;

public class PetGame {
    public static void main(String[] args)
    {
        // Scanner reads what the player types in the console
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Please enter your name: ");
        String playerName = scanner.nextLine();

        System.out.println("Hello, welcome " + playerName + "! What would you like to name your pet?");
        String petName = scanner.nextLine();

        // Build a Pet object using the constructor we wrote
        Pet myPet = new Pet(petName);

        // Printing myPet automatically uses Pet's toString()
        System.out.println("Meet your new pet: " + myPet);

        scanner.close();
    }
}
    

