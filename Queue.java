public class Queue {
    private int front, rear, capacity;
    private int queue[];

    // Constructor to initialize the queue
    public Queue(int size) {
        front = 0;
        rear = 0;
        capacity = size;
        queue = new int[capacity];
    }

    // Method to add an element to the queue (enqueue)
    void queueEnqueue(int data) {
        if (capacity == rear) {
            System.out.println("Queue is full");
            return;
        } else {
            queue[rear] = data;
            rear++;
            System.out.println(data + " added to the queue");
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.queueEnqueue(10);
        q.queueEnqueue(20);
        q.queueEnqueue(30);
        q.queueEnqueue(40);
        q.queueEnqueue(50);
        q.queueEnqueue(60);  // This will display "Queue is full"
    }
}
