package Project;

import java.util.Scanner;

public class B2 {

	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		int number = reader.nextInt();
        if (number < 50) {
            System.out.println("F");
        } if(number > 49 && number < 60) {
            System.out.println("D");
        } if(number > 59 && number < 70) {
            System.out.println("C");
        } if(number > 69 && number < 80) {
            System.out.println("B");
        } if(number > 79) {
            System.out.println("A");
        }
        reader.close();
	}
}
