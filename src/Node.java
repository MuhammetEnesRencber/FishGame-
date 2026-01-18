public class Node {
    Card card;
    Node next;

    public Node(Card card) {
        this.card = card;
        this.next = null;
    }

    Card getCard(){
        return card;
    }
}

