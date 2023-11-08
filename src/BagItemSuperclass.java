public abstract class BagItemSuperclass
{
	private int numDraws;
	private String Difficulty;
	
	BlankItem blankItem = new ItemDrawn();
	DiceItem diceItem = new ItemDrawn();
	CoinItem coinItem = new ItemDrawn();
	BagItemSuperclass()
	{
		//need to learn how to add into array
	}
	
	public abstract int ItemDrawn();
}
