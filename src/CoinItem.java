import java.util.Scanner;

public class CoinItem extends BagItemSuperclass{
	Scanner input = new Scanner(System.in);
	int currBustValue;

	@Override
	public int ItemDrawn() {
		System.out.println("Oh no! You drew a coin and need to flip it. Call...");
		System.out.println("[H]eads\n" + "[T]ails");
		String coinDraw = input.next();
		
		int roll = (int) (Math.random() * 2) + 1;
		if((coinDraw.equalsIgnoreCase("H") && roll==1) || (coinDraw.equalsIgnoreCase("T") && roll==2)) {
			System.out.println("Phew! You guessed right! Nothing happens...");
		}
		else {
			System.out.println("Oh no, you guessed wrong. Your bust total is increased by 2...");
			this.currBustValue += 2;
		}
		return currBustValue;
	}

}
