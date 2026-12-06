// Author comment: Adapted by: Rachelle Rashed
//Date accessed and adapted: November 11, 2025
// Original source: https://codehs.com/sandbox/curriculum/virtual-pet-java
// Adaptation: Improved the game by added a new action "Clean" that increases happiness and reduces hunger slighty
// Written by Karel the Dog
// Feel free to adapt and use! Just give me credit :)

import java.util.Scanner;

public class VirtualPetSimulator 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        // Get the name of the virtual pet from the user
        System.out.print("Enter a name for your virtual pet: ");
        String petName = input.nextLine();

        VirtualPet pet = new VirtualPet(petName);
        System.out.println("Welcome to the Virtual Pet Simulator, " + petName + "!");

        // Main game loop
        // Continuously asks the user what action to take with their virtual pet (feed, play, sleep, or exit).
        // Each action affects the pet's hunger, happiness, and energy levels differently.
        // After every action, time passes.
        // The game ends when the pet runs away or when the user chooses to exit.
        while (true) 
        {
            System.out.println("What would you like to do?");
            System.out.println("1. Feed");
            System.out.println("2. Play");
            System.out.println("3. Sleep");
            System.out.println("4. Clean");
            System.out.println("5. Exit");
            
            int choice = input.nextInt();

            if (choice == 1)
            {
                pet.feed();
            }
            else if (choice == 2)
            {    
                pet.play();
            }
            else if (choice == 3)
            {
                pet.sleep();
            }
            else if (choice == 4) 
            {
                pet.clean();
            }
            else if (choice == 5) 
            {
                System.out.println("Exiting program. Goodbye!");
                return;
            }
            else
            {
                System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }    
            
            // Time passes      
            pet.passTime();
            
            // Check if the pet has run away
            if (pet.checkRunAway())
            {
                return;
            }
        }
    }
}