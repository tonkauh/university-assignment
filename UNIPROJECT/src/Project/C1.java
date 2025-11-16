package Project;

import java.util.Scanner;

public class C1 {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int totalSum = 0; 
        int number;       

        System.out.println("Enter numbers (0 to stop):");

        while (true) {
            System.out.print("Input: ");
            number = reader.nextInt();

           
            if (number == 0) {
                break;
            }

            totalSum += number;
        }

        reader.close();
        System.out.println("Total sum is: " + totalSum);
    }
}
