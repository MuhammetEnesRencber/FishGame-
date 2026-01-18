class NodeDLL {
    String name;
    int score;
    NodeDLL prev;
    NodeDLL next;

    NodeDLL(String name, int score) {
        this.name = name;
        this.score = score;
        this.prev = null;
        this.next = null;
    }

    public int getScore(){
        return this.score;
    }

    public String getName(){
        return this.name;
    }
}

public class DoubleLinkedList {
    private NodeDLL head;
    private NodeDLL tail;

    public DoubleLinkedList() {
        head = null;
        tail = null;
    }

    public NodeDLL getHead(){
        return this.head;
    }

    public void addSorted(String name, int score) {
        NodeDLL newNode = new NodeDLL(name, score);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else if (score <= head.score) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else if (score >= tail.score) {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        } else {
            NodeDLL current = head.next;
            while (current.score < score) {
                current = current.next;
            }
            newNode.next = current;
            newNode.prev = current.prev;
            current.prev.next = newNode;
            current.prev = newNode;
        }
    }

    public void maintainSize() {
        if (size() > 10) {
            tail = tail.prev;
            tail.next = null;
        }
    }

    public int size() {
        int count = 0;
        NodeDLL current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        NodeDLL current = head;
        while (current != null) {
            sb.append(current.name).append(": ").append(current.score).append("\n");
            current = current.next;
        }
        return sb.toString();
    }
}

