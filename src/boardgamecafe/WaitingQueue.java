package boardgamecafe;

public class WaitingQueue {
    private WaitingNode front;
    private WaitingNode rear;
    private int size;

    public WaitingQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getSize() {
        return size;
    }

    public void enqueue(String namaPemesan, String kodeGame) {
        WaitingNode newNode = new WaitingNode(namaPemesan, kodeGame);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public WaitingNode peek() {
        return front;
    }

    public WaitingNode dequeue() {
        if (isEmpty()) {
            return null;
        }
        WaitingNode temp = front;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return temp;
    }
}