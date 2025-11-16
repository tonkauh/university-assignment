package Project;
import java.util.Scanner;
public class HelloYou {
	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		String name = reader.nextLine();
		System.out.println("Hello " + name);
		System.out.println("How are you?");
		reader.close();
	}
}