public abstract class Player {
    protected LinkedList hand;
    protected LinkedList discarded;
    protected int score;
    protected int set;

    public Player() {
        hand = new LinkedList();
        score = 0;
        set = 0;
    }

    public abstract boolean takeTurn(Game game);

    public LinkedList getHand() {
        return hand;
    }

    public void setHand(LinkedList hand){
        this.hand = hand;
    }

    public int getBooks() {
        return score;
    }
    public int getSet() {
		return set;
	}

	public void setSet(int set) {
		this.set = set;
	}

    public void checkForScore() {
        for (int i = 1; i <= 6; i++) {
            if (hand.count(i) == 4) {
                System.out.println(i + " " + i + " " + i + " " + i);
                set++;
                score = score + 10;
                hand.removeAll(i);
            }
        }
    }
}
