package Project;

import java.util.Scanner;

public class B1 {

	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		int number = reader.nextInt();
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
        reader.close();
	}
}
