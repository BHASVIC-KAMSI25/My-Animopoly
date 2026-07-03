import java.util.Scanner;

public class Dice {

    private boolean isDouble;

    private int rolled;

    public int Diceroll() {

        Scanner sc = new Scanner(System.in);

        String input = "";

        while (!input.equalsIgnoreCase("D")) {

            System.out.print("Press D to roll: ");

            input = sc.nextLine();

        }

        int die1 = (int)(Math.random() * 6) + 1;

        int die2 = (int)(Math.random() * 6) + 1;

        rolled = die1 + die2;

        isDouble = (die1 == die2);

        System.out.println("You rolled: " + die1 + " + " + die2 + " = " + rolled);

        return rolled;

    }

    public int getRolled() {

        return rolled;

    }

    public boolean isDouble() {

        return isDouble;

    }

}

