import java.util.ArrayList;
import java.util.Collections;

public class DeckOfCards {

    private ArrayList<Card> deck = new ArrayList<>();

    private String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
    };

    private String[] ranks = {
            "Ace", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen", "King"
    };

    // Create 52 cards
    public DeckOfCards() {

        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(new Card(suit, rank));
            }
        }
    }

    // Shuffle cards randomly
    public void shuffle() {
        Collections.shuffle(deck);
    }

    // Distribute 9 cards to 4 players
    public Card[][] distributeCards() {

        Card[][] players = new Card[4][9];

        int index = 0;

        for (int player = 0; player < 4; player++) {
            for (int card = 0; card < 9; card++) {
                players[player][card] = deck.get(index);
                index++;
            }
        }

        return players;
    }

    // Display cards of all players
    public void displayPlayers(Card[][] players) {

        for (int i = 0; i < players.length; i++) {

            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < players[i].length; j++) {
                System.out.println(players[i][j]);
            }
        }
    }
}