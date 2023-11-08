import java.util.ArrayList;
import java.util.Scanner;

public class MainClass {
    private static ArrayList<BagItemSuperclass> items = new ArrayList<BagItemSuperclass>();

    public static void main(String[] args) {
        // STEP 0: Initialize variables
        int numDraws = 0;
        int maxDraws = 0;
        int currBustValue = 0;
        int bustAmount = 6;
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Mystery Bag Game! Your aim is to draw all the items in the bag without going bust!");
        System.out.println("[E]asy");
        System.out.println("[M]edium");
        System.out.println("[D]ifficult");

        // STEP 1: Difficulty Selection
        String userInput = input.nextLine();
        switch (userInput.toUpperCase()) {
            case "E":
                fillBagEasy();
                maxDraws = 5;
                break;
            case "M":
                fillBagMedium();
                maxDraws = 7;
                break;
            case "D":
                fillBagDifficult();
                maxDraws = 9;
                break;
            default:
                System.out.println("Invalid Option Selected");
                return;
        }

        while (!items.isEmpty() && currBustValue < bustAmount) {
            // STEP 2: Draw items from the bag
            BagItemSuperclass drawnItem = items.remove(0);
            numDraws++;
            System.out.println("\nTime to Draw! Your are on draw " + numDraws + " out of " + maxDraws);
            System.out.println("Your current bust value is " + currBustValue + " of " + bustAmount);
            currBustValue += drawnItem.ItemDrawn();
            System.out.println("\nType anything to draw");
            String draw = input.next();
        }

        // STEP 3: Game Outcome
        if (currBustValue >= bustAmount) {
            System.out.println("Game Over! You went bust on draw " + numDraws + " of " + (numDraws + items.size()));
        } else {
            System.out.println("Game Over! You drew all the items! Well done!");
        }
    }

    public static void fillBagEasy() {
        for (int i = 0; i < 5; i++) {
            items.add(new BlankItem());
        }
    }

    public static void fillBagMedium() {
    	for (int i = 0; i < 9; i++) {
            double val = Math.random();
            if (val < 0.7) {
                items.add(new BlankItem());
            } else  {
                items.add(new DiceItem());
            }
        }
    }

    public static void fillBagDifficult() {
        for (int i = 0; i < 9; i++) {
            double val = Math.random();
            if (val < 0.4) {
                items.add(new BlankItem());
            } else if (val < 0.6) {
                items.add(new DiceItem());
            } else {
                items.add(new CoinItem());
            }
        }
    }

    public static BagItemSuperclass GenerateNewBagItem(double diceChance, double coinChance) {
        double val = Math.random();
        if (val < diceChance) {
            return new DiceItem();
        } else if (val < diceChance + coinChance) {
            return new CoinItem();
        } else {
            return new BlankItem();
        }
    }
}