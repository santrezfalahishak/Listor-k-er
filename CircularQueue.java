public class CircularQueue<T> {

    private T[] queue;
    private int front;
    private int rear;
    private int size;

    @SuppressWarnings("unchecked")
    public CircularQueue(int capacity) {
        queue = (T[]) new Object[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == queue.length;
    }

    public void enqueue(T obj) {

        if(isFull()) {
            throw new IllegalStateException("Queue is full");
        }

        queue[rear] = obj;

        rear = (rear + 1) % queue.length;

        size++;
    }

    public T dequeue() {

        if(isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        T removed = queue[front];

        queue[front] = null;

        front = (front + 1) % queue.length;

        size--;

        return removed;
    }

    public T peek() {

        if(isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return queue[front];
    }
}