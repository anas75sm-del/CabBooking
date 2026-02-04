package UserInput;

import java.util.Scanner;

public class UserInput {
	private static Scanner scanner = new Scanner(System.in);
	
	public static String getUserTextInput(String message) {
		System.out.println(message);
		String input = scanner.nextLine();
		return input;
	}
	
	public static int getUserIntInput(String message) {
		while(true) {
			try {
				System.out.println(message);
				int input = scanner.nextInt();
				scanner.nextLine();
				return input;
			}
			catch(Exception e) {
				System.out.println("Please Enter a Valid Input");
				scanner.nextLine();
			}
		}
	}
	
	public static double getUserDoubleInput(String message) {
		while(true) {
			try {
				System.out.println(message);
				double input = scanner.nextDouble();
				scanner.nextLine();
				return input;
			}
			catch(Exception e) {
				System.out.println("Please Enter a Valid Input");
				scanner.nextLine();
			}
		}
	}
}
