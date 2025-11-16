package Project;

import java.util.Scanner;

public class B3 {

	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		int temp = reader.nextInt();
		String result = (temp >= 30) ? "Hot" : "Normal";
		System.out.println(result);
		reader.close();
	}

}
