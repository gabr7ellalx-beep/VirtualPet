import java.util.Scanner;

public class PetGame
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String playerName = scanner.nextLine();

        System.out.println("Hello, welcome " + playerName + "! What would you like to name your pet?");
        String petName = scanner.nextLine();

        Pet myPet = new Pet(petName);
        System.out.println("Meet your new pet: " + myPet);

        // menu loop keeps going until the user picks 4
        int choice;
        do
        {
            showMenu();
            choice = getChoice(scanner);

            // switch = do something different for each number
            switch (choice)
            {
                case 1:
                    System.out.println("Dress up coming soon!");
                    break;
                case 2:
                    System.out.println("Memory game coming soon!");
                    break;
                case 3:
                    System.out.println(myPet);   // shows name, level and xp
                    break;
                case 4:
                    System.out.println("Bye " + playerName + "!");   // exit message
                    break;
            }
        }
        while (choice != 4);

        scanner.close();
    }

    // just prints the menu so main doesnt get messy
    private static void showMenu()
    {
        System.out.println();
        System.out.println("What do you want to do?");
        System.out.println("1) Dress up");
        System.out.println("2) Memory game");
        System.out.println("3) Check progress");
        System.out.println("4) Quit");
    }

    // keeps asking till they type 1-4, then turns it into a number
    private static int getChoice(Scanner scanner)
    {
        String answer;
        do
        {
            System.out.print("Enter 1-4: ");
            answer = scanner.nextLine();   // text first so abc cant crash it
        }
        while (!(answer.equals("1") || answer.equals("2")
                || answer.equals("3") || answer.equals("4")));

        return Integer.parseInt(answer);   // converting and then returning the number back to an integer now that we know it's 1-4
    }
}