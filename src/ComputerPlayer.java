import java.util.Random;

public class ComputerPlayer extends Player {
    private Random random;

    public ComputerPlayer() {
        super();
        random = new Random();
    }

    @Override
    public boolean takeTurn(Game game) {
        if (hand.getHead() != null) {
            int rank = getRandomRank();
            System.out.println("Computer asks: " + rank);
            return game.handleRequest(this, game.getHumanPlayer(), rank);
        }
        return false;
    }

    private int getRandomRank() {
        Node current = hand.getHead();
        int count = 0;
        while (current != null) {
            count++;
            current = current.next;
        }
        int index = random.nextInt(count);
        current = hand.getHead();
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.card.getRank();
    }
    public int checkAIDiscarded() {
    	int discard = 0;
    	LinkedList hand = this.getHand();  // Elin LinkedList nesnesi
        
        // Kartların hangi rank'tan kaç tane olduğunu tutacağız
        int minCount = Integer.MAX_VALUE;
        
        // En az bulunan kart sayısını bul
        Node current = hand.getHead();
        while (current != null) {
            int cardCount = hand.count(current.card.getRank());
            minCount = Math.min(minCount, cardCount);
            current = current.next;
        }
        if(hand.size()>9) {
        // Az bulunan kartları bul ve discard et
        current = hand.getHead();
        while (current != null) {
            if (hand.count(current.card.getRank()) == minCount) {
                // Eğer bu kartın sayısı en az olanla eşitse, stack'e at ve listeden çıkar
                discarded.add(current.card);
                hand.remove(current.card.getRank());
            }
            current = current.next;
            discard++;
       }}
        return discard;
    }
}
