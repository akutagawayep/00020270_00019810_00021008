package decorator;

import java.util.Scanner;

public class ConsoleMenu {

    private Scanner scanner;

    public ConsoleMenu() {
        scanner = new Scanner(System.in);
    }

    private void printOptions(String title, String[] options) {
        System.out.println("   ");
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println(" " + (i + 1) + " - " + options[i]);
        }
    }

    public String readLine(String prompt) {
        System.out.println("   ");
        System.out.println(prompt);
        return scanner.nextLine().trim();
    }

    public void close() {
        scanner.close();
    }

    public int readChoice(String title, String[] options) {
        while (true) {
            printOptions(title, options);
            String input = readLine("Your choice: ");
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                choice = -1;
            }

            if (choice >= 1 && choice <= options.length) {
                return choice;
            }
            System.out.println("Please type a number from 1 to " + options.length + ".");
        }
    }
}
