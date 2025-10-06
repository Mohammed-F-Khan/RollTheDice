package com.pluralsight;

public class RollTheDice {
    public static void main(String[] args) {
        Dice dice = new Dice();       // The die roller
        int roll1, roll2;             // The pair of dice

        int twoCounter = 0;           // The numbers we need
        int fourCounter = 0;
        int sixCounter = 0;
        int sevenCounter = 0;

        // To roll the dice exactly 100 times.

        for (int i = 1; i <= 100; i++) {
            roll1 = dice.roll();
            roll2 = dice.roll();
            int sum = roll1 + roll2;

            System.out.printf("Roll %d: %d - %d   Sum: %d%n", i, roll1, roll2, sum);

            // update the counter when the numbers are matching.
            if (sum == 2) twoCounter++;
            if (sum == 4) fourCounter++;
            if (sum == 6) sixCounter++;
            if (sum == 7) sevenCounter++;

            // Show the results.
            System.out.println();
            System.out.println("===Totals===");
            System.out.println("Sum of 2; " + twoCounter);
            System.out.println("Sum of 4: " + fourCounter);
            System.out.println("Sum of 6 " + sixCounter);
            System.out.println("Sum of 7: " + sevenCounter);
        }
    }
}
