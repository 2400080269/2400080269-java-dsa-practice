public class ArrayQueue {
    private int[] data = new int[5];
    private int front = 0;
    private int rear = 0;

    void enqueue(int value) {
        if (rear == data.length) {
            System.out.println("Queue is full");
            return;
        }
        data[rear++] = value;
    }

    int dequeue() {
        if (front == rear) throw new IllegalStateException("Queue is empty");
        return data[front++];
    }

    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue());
    }
}
