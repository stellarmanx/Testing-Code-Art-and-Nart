import java.util.Scanner; // We import the "Scanner" with this command.


// This declares the class that we are opening.
public class EvenOrOdd {
    public static void main(String[] args) {

         // This creates the scanner that we are going to use.
        Scanner input = new Scanner(System.in);
        
        // Give the user an option to pick a number.
        System.out.println("Pick a number: ");
        
        // Read the integer number from the user.
        int number = input.nextInt();
        

        // Checks if the number the user gave is divisable by 2.
        if (number % 2 == 0) {

            // If divisable by two, its even.
            System.out.println(number + " is even.");

            // If not divisable by two, its odd.
        } else {
            System.out.println(number + " is odd.");
        }

        }
    }
