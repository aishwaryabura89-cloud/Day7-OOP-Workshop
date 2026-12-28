public class DeckOfCardsTest {

    public static void main(String[] args) {

        DeckOfCards deck = new DeckOfCards();

        System.out.println("===== DECK OF CARDS =====");

        deck.shuffle();

        System.out.println("\nCards distributed among 4 players:");

        Card[][] players = deck.distributeCards();

        deck.displayPlayers(players);
    }
}