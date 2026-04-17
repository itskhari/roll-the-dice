package com.pluralsight;

public class RollTheDiceApp {
    public static void main(String[] args) {

        Dice dice1 = new Dice();
        Dice dice2 = new Dice();

        int counter2 = 0;
        int counter4 = 0;
        int counter6 = 0;
        int counter7 = 0;

        for (int i = 1; i <= 100; i++) {
            int roll1 = dice1.roll();
            int roll2 = dice2.roll();

            int dicetotal = roll1 + roll2;

            System.out.println("Roll " + i + ": " + roll1 + " + " + roll2 + " Sum: " + dicetotal);

            if (dicetotal == 2) counter2++;
            if (dicetotal == 4) counter4++;
            if (dicetotal == 6) counter6++;
            if (dicetotal == 7) counter7++;
        }

        System.out.println("Twos: " + counter2);
        System.out.println("Fours: " + counter4);
        System.out.println("Sixes: " + counter6);
        System.out.println("Sevens: " + counter7);

    }
}
