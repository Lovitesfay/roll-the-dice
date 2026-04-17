package com.pluralsight;

public class Dice {
    public static void main(String[] args) {
        // create instance
        Dice dice = new Dice();
        // declare vriables
        int roll1;
        int roll2;


        int twoCounter = 1;
        int fourCounter = 1;
        int sixCounter = 1;
        int sevenCounter = 1;

        //execute a while loop
        int i = 1;
        while (i <= 100) {
            roll1 = dice.roll();
            roll2 = dice.roll();
            int sumDice = roll1 + roll2;
            System.out.println("Roll " + i + ": " + roll1 + " - " + roll2 + " Sum: " + sumDice);
            System.out.println(i);
            i++;




            if (sumDice == 2) {
                twoCounter++;
            }
            if (sumDice == 2) {
                fourCounter++;
            }
            if (sumDice == 2) {
                sixCounter++;

            }
            if (sumDice == 2) {
                sevenCounter++;
            }

        }
        System.out.println("twoCounter" + twoCounter);
        System.out.println("fourCounter" + fourCounter);
        System.out.println("sixCounter" + sixCounter);
        System.out.println("sevenCounter" + sevenCounter);
    }
        //creating method
    public int roll() {
        int randomNumber; return (int) (Math.random() * 6) + 1;
    }
    }
