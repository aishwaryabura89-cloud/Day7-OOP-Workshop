public class PlayerQueue {

    private PlayerNode front;
    private PlayerNode rear;

    // Add player to queue
    public void enqueue(Player player) {

        PlayerNode newNode = new PlayerNode(player);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Remove player from queue
    public Player dequeue() {

        if (front == null) {
            return null;
        }

        Player player = front.player;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return player;
    }

    public boolean isEmpty() {
        return front == null;
    }
}