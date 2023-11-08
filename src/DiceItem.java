import java.util.Random;
public class DiceItem extends BagItemSuperclass{
	int currBustValue;
	
	DiceItem(){
		
	}
	@Override
	public int ItemDrawn() {
		Random ran = new Random();
		
		System.out.println("Oh no! You drew a four-sized die and need to roll it...");
		
		int roll = ran.nextInt(4);
		System.out.println("You rolled a " + roll + " so that will be added to your bust total!");
		this.currBustValue += roll;
		return currBustValue;
	}

}

