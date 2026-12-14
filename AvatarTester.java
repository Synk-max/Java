
/**
 * The AvatarTester class tests the Avatar class by asking the user to enter an avatar name
 * and creating an Avatar object with an initial level of zero
 * 
 * Milind Tuladhar
 * Dec 3rd
 */
import java.util.Scanner;


public class AvatarTester
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        // Ask the user for the avatar's name
        System.out.print("Enter your avatar's name: ");
        String name = input.nextLine();

        // Create an Avatar object starting at level 0
        Avatar player1 = new Avatar(name, 0);

        // Ask for the level change in each of 3 games
        for (int i = 1; i <= 3; i++)
        {
            System.out.print("Enter the level change for game " + i + ": ");
            int levelChange = Integer.parseInt(input.nextLine());

            player1.updateLevel(levelChange);
        }

        // Display the final avatar information
        System.out.println("\nAvatar Results");
        System.out.println("Name: " + player1.getName());
        System.out.println("Current Level: " + player1.getLevel());

        input.close();
    }
}
