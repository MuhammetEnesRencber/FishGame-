public class LinkedList {
    private Node head;

    public LinkedList() {
        head = null;
    }

    public Node getHead(){
        return head;
    }

    public boolean isEmpty(){
        return (head == null);
    }

    public void add(Card card) {
        Node newNode = new Node(card);
        newNode.next = head;
        head = newNode;
    }

    public boolean contains(int rank) {
        Node current = head;
        while (current != null) {
            if (current.card.getRank() == rank) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int count(int rank) {
        int count = 0;
        Node current = head;
        while (current != null) {
            if (current.card.getRank() == rank) {
                count++;
            }
            current = current.next;
        }
        return count;
    }
    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
        	current = current.next;
        	count++;
            }
        return count;
        }
     


    public Card removeFirst(){
        Card ret = head.getCard();
        head = head.next;
        return ret;
    }

    public Card remove(int rank) {
        Node current = head;
        Node previous = null;

        while (current != null) {
            if (current.card.getRank() == rank) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                return current.card;
            }
            previous = current;
            current = current.next;
        }

        return null;
    }


    public Card removeAt(int index) {
        if (index < 0 || head == null) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds");
        }

        Node current = head;
        Node previous = null;
        int currentIndex = 0;

        while (current != null && currentIndex < index) {
            previous = current;
            current = current.next;
            currentIndex++;
        }

        if (current == null) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds");
        }

        if (previous == null) {
            head = head.next;
        } else {
            previous.next = current.next;
        }

        return current.card;
    }

    public void removeAll(int rank) {
        Node current = head;
        Node prev = null;

        while (current != null) {
            if (current.card.getRank() == rank) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                current = current.next;
                continue;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        Node current = head;
        while (current != null) {
            builder.append(current.card.toString()).append(" "); 
            current = current.next;
        }
        return builder.toString().trim();
    }
}

