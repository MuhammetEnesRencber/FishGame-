
public class Card {
   
   
    private String type;
    private int rank; 

    public Card(int rank) {
    	this.type = "NUMBER";
        this.rank = rank;
    }

    public Card(String type) {
        this.type = type;
        this.rank = -1; }

    public String getType() {
        return type;
    }

    public int getRank() {
        return rank;
    }
    @Override
    public String toString() {
        if ("NUMBER".equalsIgnoreCase(type) || type == null) {
            return String.valueOf(rank);  
        } else {
            switch (type.toUpperCase()) {
                case "J": return "J";
                case "R": return "R";
                case "S": return "S";
                case "W": return "W";
                default: return "?";
            }
        }
    }
}