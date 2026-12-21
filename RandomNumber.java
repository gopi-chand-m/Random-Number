package com.randomnumber;

import java.util.Random;
import java.util.Scanner;

public class RandomNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String choice = "yes";

        while (choice.equalsIgnoreCase("yes")) {

            int targetNumber = random.nextInt(10) + 1;
            int attempts = 3;

            System.out.println("Guess the number between 1 and 10. You have " + attempts + " chances.");

            for (int i = 1; i <= attempts; i++) {

                System.out.print("Attempt " + i + ": Enter your guess: ");

                int guess = scanner.nextInt();

                if (guess < 1 || guess > 10) {

                    System.out.println("Please enter a number between 1 and 10.");
                    i--;
                    continue;
                }

                if (guess == targetNumber) {

                    System.out.println("Congratulations! You guessed the correct number.");
                    break;

                } else {

                    System.out.println("Wrong guess!");
                }
            }

            // Ask the user to continue or exit
            scanner.nextLine();

            System.out.print("Do you want to continue? (yes/no): ");
            choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                System.out.println("Thank you for playing!");
                break;
            }
        }

        scanner.close();
    }
}