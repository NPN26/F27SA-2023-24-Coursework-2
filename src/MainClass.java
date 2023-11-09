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
        
        // Introduction and menu
        System.out.println("Welcome to the Mystery Bag Game! Your aim is to draw all the items in the bag without going bust!");
        System.out.println("[E]asy");
        System.out.println("[M]edium");
        System.out.println("[D]ifficult");

        // STEP 1: Difficulty Selection
        String userInput = input.nextLine();
        if (userInput.equalsIgnoreCase("e")){
            	GenerateNewBagItem();
                maxDraws = 5;
        }
        else if(userInput.equalsIgnoreCase("m")) {
            	GenerateNewBagItem(0.3);
                maxDraws = 7;
        }
        else if(userInput.equalsIgnoreCase("d")){
            	 GenerateNewBagItem(0.2, 0.4);
                maxDraws = 9;
        }
        else {
        	System.out.println("invalid option");
        	System.exit(0);
        }
        // STEP 2: Draw items from the bag
        while (!items.isEmpty() && currBustValue < bustAmount) {
            // Draw outcome
            System.out.println("\nTime to Draw! Your are on draw " + numDraws + " out of " + maxDraws);
            System.out.println("Your current bust value is " + currBustValue + " of " + bustAmount);
            
            
            System.out.println("\nType anything to draw");
            String draw = input.next();
            
            // Drawing an item
            BagItemSuperclass drawnItem = items.remove(0);
            numDraws++;
            currBustValue += drawnItem.ItemDrawn();
            
        }

        // STEP 3: Game Outcome
        if (currBustValue >= bustAmount) {
            System.out.println("Game Over! You went bust on draw " + numDraws + " of " + (numDraws + items.size()));
        } else {
            System.out.println("Game Over! You drew all the items! Well done!");
        }
    }
    // Easy difficulty
    public static BagItemSuperclass GenerateNewBagItem() {
        for (int i = 0; i < 5; i++) {
        	items.add(new BlankItem());
        }
		return null;
    }
    // Medium difficulty
    public static BagItemSuperclass GenerateNewBagItem(double diceChance) {
    	for (int i = 0; i < 7; i++) {
            double val = Math.random();
            if (val < diceChance) {
            	items.add(new DiceItem());
            } else  {
            	items.add(new BlankItem());
            }
        }
		return null;
    }
    // Hard difficulty
    public static BagItemSuperclass GenerateNewBagItem(double diceChance, double coinChance) {
        for (int i = 0; i < 9; i++) {
            double val = Math.random();
            if (val < coinChance) {
            	items.add(new CoinItem());
            } else if (val < (diceChance+coinChance)) {
            	items.add(new DiceItem());
            } else {
            	items.add(new BlankItem());
            }
        }
		return null;
    }
}