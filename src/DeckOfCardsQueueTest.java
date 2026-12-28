import java.util.Random;

public class DeckOfCardsQueueTest {

    public static void main(String[] args) {

        String[] suits = {
                "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
                "Ace", "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack", "Queen", "King"
        };

        // Create 52 cards using an array
        Card[] deck = new Card[52];

        int index = 0;

        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = new Card(suit, rank);
            }
        }

        // Shuffle the deck using Fisher-Yates algorithm
        Random random = new Random();

        for (int i = deck.length - 1; i > 0; i--) {

            int j = random.nextInt(i + 1);

            Card temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }

        // Create a queue of players
        PlayerQueue playerQueue = new PlayerQueue();

        int cardIndex = 0;

        // Create four players and distribute nine cards each
        for (int i = 1; i <= 4; i++) {

            Player player = new Player(i);

            for (int j = 0; j < 9; j++) {
                player.addCard(deck[cardIndex++]);
            }

            // Sort each player's cards
            player.sortCards();

            // Add player to player queue
            playerQueue.enqueue(player);
        }

        // Display players and their sorted cards
        System.out.println("===== DECK OF CARDS USING QUEUE =====");

        while (!playerQueue.isEmpty()) {

            Player player = playerQueue.dequeue();

            player.displayCards();
        }

        System.out.println("\nRemaining cards in deck: "
                + (deck.length - cardIndex));
    }
}