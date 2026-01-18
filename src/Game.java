import java.io.*;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Game {
    private final HumanPlayer humanPlayer;
    private final ComputerPlayer computerPlayer;
    private final LinkedList drawPile;
    private DoubleLinkedList highScores = new DoubleLinkedList();
    private int turnCount;
    private final LinkedList table;
    public Game() {
        humanPlayer = new HumanPlayer();
        computerPlayer = new ComputerPlayer();
        drawPile = new LinkedList();
		table = new LinkedList();  
        turnCount = 0;
        readHighScores();
        initializeDeck();
        shuffleAndDeal();
        addSpecialActionCards();
        shuffleAndDeal2();
      
        
    }

    private void initializeDeck() {
        for (int i = 1; i <= 6; i++) {
            for (int j = 0; j < 4; j++) {
                drawPile.add(new Card(i));
            }
        }
    }

    private void shuffleAndDeal() { 
        // shuffle
        Random rand = new Random();
        int decr = 0;

        // deal
        for (int i = 0; i < 7; i++) {
            int rand_index = rand.nextInt(24 - decr);
            humanPlayer.getHand().add(drawPile.removeAt(rand_index));
            decr++;
            rand_index = rand.nextInt(24 - decr);
            computerPlayer.getHand().add(drawPile.removeAt(rand_index));
            decr++;
        }
    }
    public void addSpecialActionCards() {
    	
                 drawPile.add(new Card("J"));
                 drawPile.add(new Card("R"));
                 drawPile.add(new Card("S"));
                 drawPile.add(new Card("W"));
                 
    }
    private void shuffleAndDeal2() { 
        // shuffle
        Random rand = new Random();
        int decr = 0;

        // deal
        for (int i = 0; i < 14; i++) {
            int rand_index = rand.nextInt(14 - decr);
            table.add(drawPile.removeAt(rand_index));
            decr++;
            }
        }
    private void readHighScores() {
        File file = new File("highscoretable.txt");
        if (!file.exists()) {
            System.out.println("Highscore file not found, starting fresh.");
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int lastSpaceIndex = line.lastIndexOf(" ");
                if (lastSpaceIndex == -1) continue;

                String name = line.substring(0, lastSpaceIndex).trim();
                int score = Integer.parseInt(line.substring(lastSpaceIndex + 1).trim());

                highScores.addSorted(name, score);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Highscore file not found, starting fresh.");
        } catch (NumberFormatException e) {
            System.out.println("Error parsing score from the highscore file.");
        }
    }


    private void writeHighScores() {
        try (PrintWriter out = new PrintWriter(new FileWriter("highscoretable.txt"))) {
            NodeDLL current = highScores.getHead();
            while (current != null) {
                out.println(current.getName() + " " + current.getScore());
                current = current.next;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void start() {
        turnCount++;

        while (!isGameOver()) {
            boolean keepGoing;
            System.out.println("Turn: " + turnCount + "                                                      ");
            System.out.println("****************************");
            System.out.println("          " +"Table");
            displayHands();
            keepGoing = humanPlayer.takeTurn(this);
            humanPlayer.checkForScore();
            System.out.println("---------------------------------------------------------------------------------------");
            turnCount++;

            while(keepGoing){
                System.out.println("Turn: " + turnCount + "                                                   ");
                System.out.println("****************************");
                System.out.println("          " +"Table");
                displayHands();
                keepGoing = humanPlayer.takeTurn(this);
                humanPlayer.checkForScore();
                System.out.println("---------------------------------------------------------------------------------------");
                turnCount++;
            }

            if (!isGameOver()) {
                System.out.println("Turn: " + turnCount + "                                                     ");
                System.out.println("****************************");
                System.out.println("          " +"Table");
                displayHands();
                keepGoing = computerPlayer.takeTurn(this);
                computerPlayer.checkForScore();
                System.out.println("---------------------------------------------------------------------------------------");
                turnCount++;

                while(keepGoing){
                    System.out.println("Turn: " + turnCount + "                                        ");
                    System.out.println("****************************");
                    System.out.println("          " +"Table");
                    displayHands();
                    keepGoing = computerPlayer.takeTurn(this);
                    computerPlayer.checkForScore();
                    System.out.println("---------------------------------------------------------------------------------------");
                    turnCount++;
                }
            }
        }

        determineWinner();
    }



    public boolean handleRequest(Player requester, Player responder, int rank) {
        LinkedList responderHand = responder.getHand();
        LinkedList requesterHand = requester.getHand();
        boolean found = false;

        if (responderHand.contains(rank)) {
            Card cardToRemove = responderHand.remove(rank);

            if (cardToRemove != null) {
                requesterHand.add(cardToRemove);
            }
            found = true;
        }

        if (!found) {
            System.out.println(responder instanceof HumanPlayer ? "You say 'Go Fish'" : "Computer says 'Go Fish'");
            if (!drawPile.isEmpty()) {
                Card drawnCard = drawPile.removeFirst();
                requesterHand.add(drawnCard);
            }
        }

        responder.setHand(responderHand);
        requester.setHand(requesterHand);
        return found;
    }
    

    private void displayHands() {
    	System.out.println(table.toString());
        System.out.println("You:      " + humanPlayer.getHand().toString() +"    set: " + humanPlayer.getSet() + "     score: " + humanPlayer.getBooks() + "    discarded:" + humanPlayer.checkHumanDiscarded() );
        System.out.println("Computer: " + computerPlayer.getHand().toString() +"    set: " + computerPlayer.getSet() + "     score: " + computerPlayer.getBooks() + "   discarded:" + computerPlayer.checkAIDiscarded());
    }

    private boolean isGameOver() {
        return humanPlayer.getHand().isEmpty() || computerPlayer.getHand().isEmpty() || table.isEmpty();
    }

    private void determineWinner() {
        int humanBooks = humanPlayer.getBooks();
        int computerBooks = computerPlayer.getBooks();

        if (humanBooks > computerBooks) {
            System.out.println("You win the game !!\n\n");

            Scanner scanName = new Scanner(System.in);
            System.out.print("What is your name: ");
            String userName = scanName.nextLine();
            highScores.addSorted(userName, turnCount);
            highScores.maintainSize();
            writeHighScores();

            System.out.println("High Score Table\n");
            System.out.println(highScores.toString());

        } else if (humanBooks < computerBooks) {
            System.out.println("Computer wins!");
        } else {
            System.out.println("Game is over." + "\n" + "Tie!");
        }

    }

    public Player getHumanPlayer() {
        return humanPlayer;
    }

    public Player getComputerPlayer() {
        return computerPlayer;
    }
}

