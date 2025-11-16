package Project;
import java.util.Scanner;
public class Snippet {
	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		System.out.println("Input your name");
		String name = reader.nextLine();
		System.out.println("Input your age");
		int age = reader.nextInt();
		System.out.println("Hello " + name + ",Next year you will be " + (age+1));
		reader.close();
	}
}