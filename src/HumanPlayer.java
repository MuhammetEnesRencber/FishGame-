import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner scanner;
    public HumanPlayer() {
        super();
        scanner = new Scanner(System.in);
    }

    @Override
    public boolean takeTurn(Game game) {
        System.out.print("You ask: ");
        int rank = scanner.nextInt();
        while (!hand.contains(rank)) {
            System.out.println("You must ask for a rank you have in your hand.");
            System.out.println("You ask: ");
            rank = scanner.nextInt();
        }
        return game.handleRequest(this, game.getComputerPlayer(), rank);
    }

    private String handToString() {
        StringBuilder sb = new StringBuilder();
        Node current = hand.getHead();
        while (current != null) {
            sb.append(current.card.getRank()).append(" ");
            current = current.next;
        }
        return sb.toString().trim();
    }
    public int checkHumanDiscarded() {
    	int discard = 0;
    	LinkedList hand = this.getHand();
    	Node current = hand.getHead();
    	if(hand.size()>9) {
    		 Scanner scanner = new Scanner(System.in);
    	        System.out.print("Hangi kartı atmak istersiniz? Seçim için kartın rank'ını yazın: ");
    	        int selectedRank = scanner.nextInt();  // Kullanıcının seçtiği kartın rank'ı
    	        if (hand.contains(selectedRank)) {
    	            Card selectedCard = hand.remove(selectedRank);  // Kartı eldeki hand'den çıkar
    	            discarded.add(selectedCard);  // Discard stack'ine ekle
    	            discard++;
    	        } 
    	}
    	return discard;
       }

	
}
