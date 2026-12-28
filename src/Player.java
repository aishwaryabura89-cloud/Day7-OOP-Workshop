public class Player {

    private int playerId;
    private CardQueue cardQueue;

    public Player(int playerId) {
        this.playerId = playerId;
        this.cardQueue = new CardQueue();
    }

    public int getPlayerId() {
        return playerId;
    }

    public void addCard(Card card) {
        cardQueue.enqueue(card);
    }

    public void displayCards() {
        System.out.println("\nPlayer " + playerId + " Cards:");
        cardQueue.display();
    }
    public void sortCards() {
        cardQueue.sortByRank();
    }
}