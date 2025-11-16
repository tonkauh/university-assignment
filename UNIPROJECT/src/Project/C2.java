package Project;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class C2 {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int choice;
        do {

            System.out.println("1. Say Hello");
            System.out.println("2. Show Time");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");

            try {
                choice = reader.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                reader.next(); 
                choice = 0;     
                continue;       
            }


            switch (choice) {
                case 1:
                    System.out.println("Hello! Welcome to the Java Menu System.");
                    break;
                case 2:
                    LocalTime currentTime = LocalTime.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                    System.out.println("Current Time: " + currentTime.format(formatter));
                    break;
                case 3:
                    System.out.println("Exiting the program. Goodbye! 👋");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }

        } while (choice != 3);

        reader.close();
    }
}