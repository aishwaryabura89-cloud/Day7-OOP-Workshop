public class CardQueue {

    private CardNode front;
    private CardNode rear;

    // Add card to the queue
    public void enqueue(Card card) {

        CardNode newNode = new CardNode(card);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Remove card from the queue
    public Card dequeue() {

        if (front == null) {
            return null;
        }

        Card card = front.card;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return card;
    }

    // Check whether queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Display all cards
    public void display() {

        CardNode current = front;

        while (current != null) {
            System.out.println(current.card);
            current = current.next;
        }
    }
    // Sort cards by rank using linked-list insertion sort
    public void sortByRank() {

        CardNode sorted = null;
        CardNode current = front;

        while (current != null) {

            CardNode nextNode = current.next;

            if (sorted == null ||
                    getRankValue(current.card.getRank()) <
                            getRankValue(sorted.card.getRank())) {

                current.next = sorted;
                sorted = current;

            } else {

                CardNode temp = sorted;

                while (temp.next != null &&
                        getRankValue(temp.next.card.getRank()) <=
                                getRankValue(current.card.getRank())) {

                    temp = temp.next;
                }

                current.next = temp.next;
                temp.next = current;
            }

            current = nextNode;
        }

        front = sorted;

        rear = front;

        if (rear != null) {
            while (rear.next != null) {
                rear = rear.next;
            }
        }
    }

    // Assign numerical values to card ranks
    private int getRankValue(String rank) {

        switch (rank) {
            case "Ace": return 1;
            case "2": return 2;
            case "3": return 3;
            case "4": return 4;
            case "5": return 5;
            case "6": return 6;
            case "7": return 7;
            case "8": return 8;
            case "9": return 9;
            case "10": return 10;
            case "Jack": return 11;
            case "Queen": return 12;
            case "King": return 13;
            default: return 0;
        }
    }
}