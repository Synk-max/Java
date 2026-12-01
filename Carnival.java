
/**
 * This program allows carnival ticket to calculate ticket prices and generate tickets for guests.
 *
 * Milind Tuladhar
 * Nov 28
 */
import java.util.Scanner;
public class Carnival
{
    public static void printTicket(String name, String id, double price)
    {
        System.out.println("Welcome to the Carnival, " + name + "!");
        System.out.println("Your user ID is " + id);
        System.out.println("The cost of your ticket is $" + price + ".");
        System.out.println("Have a great time at the Carnival today!");
    }

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        String choice = "Y";
        
        //User input choice that stays true for choice=Y
        while (choice.equalsIgnoreCase("Y"))
        {
            //To Get the user's full name
            System.out.print("Enter your first and last name: ");
            String name = input.nextLine();

            //To Get the user's age
            System.out.print("Enter your age: ");
            int age = input.nextInt();
            input.nextLine();   //input line that clears the input buffer
            //To Ask if the user is a first responder
            System.out.print("Are you a first responder? (Y/N): ");
            String firstResponder = input.nextLine();

            //To Ask if the user is a veteran
            System.out.print("Are you a veteran? (Y/N): ");
            String veteran = input.nextLine();
            
            //To Determine ticket price based on age
            double price;

            if (age > 18)
            {
            price = 12;

            // Apply 50% discount if eligible
            if (firstResponder.equalsIgnoreCase("Y") || veteran.equalsIgnoreCase("Y"))
            {
                 price = price * 0.5;
            }
            }
            else if (age < 3)
            {
                price = 2;
            }
            else if (age <= 5)
            {
                price = 9;
            }
            else
            {
                price = 11;
            }

            // Generate user ID
            String firstInitial = name.substring(0, 1);

            int space = name.indexOf(" ");

            String lastName = name.substring(space + 1);

            int randomNumber = (int)(Math.random() * 1000) + 1;

            String id = firstInitial + lastName + randomNumber;

            // Print the ticket
            printTicket(name, id, price);

            //To Ask if the user wants another ticket
            
            System.out.print("Would you like to purchase another ticket? (Y/N): ");
            choice = input.nextLine();
        }

        System.out.println("Have a fun time at the carnival today!");
    }
}

