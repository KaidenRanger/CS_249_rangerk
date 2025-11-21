package edu.rangerk.assign03;

import java.util.Scanner;

public class Hallmark {
    public static GreetingCard generateCard(Scanner input) {
        System.out.println("Enter boundary character:");
        char boundary = input.nextLine().charAt(0);

        System.out.println("Enter number of lines:");
        int numLines = Integer.parseInt(input.nextLine());

        System.out.println("Enter lines:");
        String[] lines = new String[numLines];
        for (int i = 0; i < numLines; i++) {
            lines[i] = input.nextLine();
        }

        return new GreetingCard(lines, boundary); // no printing here
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GreetingCard card = generateCard(input);
        System.out.println("For any occasion:");
        System.out.print(card);
    }
}
