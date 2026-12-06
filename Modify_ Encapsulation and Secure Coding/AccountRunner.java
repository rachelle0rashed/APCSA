import java.util.Scanner;

public class AccountRunner 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        // Creates a new account object
        UserAccount account = new UserAccount("Ada Lovelace", 
            "1/3/2012", "coding4l!fe@gmail.com", 
            "password1234", "1111222233334444");

        // Uncommenting lines 15-17 should cause an error because the setEmail method is private
        // System.out.println("Email address on file: " + account.getEmail());
        // account.setEmail("byte.bandit@blackhat.com");
        // System.out.println("Email address on file: " + account.getEmail());
        
        // Ask the user for their password
        System.out.println("Password: ");
        String inputPassword = scanner.nextLine();

        // Ask the user for the new email
        System.out.println("New email: ");
        String newEmail = scanner.nextLine();

        // Call the changeEmail method
        account.changeEmail(inputPassword, newEmail); 

    }
}