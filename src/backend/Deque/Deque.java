package backend.Deque;

public class Deque<T> {
    Node<T> front;
    Node<T> rear;
    int size;

    public Deque() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void addAtFirst(T item) {
        Node<T> newNode = new Node<>(item);
        if (IsEmpty()) {
            front = rear = newNode;
        } else {
            newNode.next = front;
            front.prev = newNode;
            front = newNode;
        }
        size++;
    }

    public void addAtLast(T item) {
        Node<T> newNode = new Node<>(item);
        if (IsEmpty()) {
            front = rear = newNode;
        } else {
            newNode.prev = rear;
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public T removeAtFirst() {
        if (IsEmpty()) {
            System.out.println("backend.Deque Is Empty ..");
            return null;
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        } else {
            front.prev = null;
        }
        size--;
        return data;
    }

    public T removeAtLast() {
        if (IsEmpty()) {
            System.out.println("backend.Deque Is Empty ..");
            return null;
        }
        T data = rear.data;
        rear = rear.prev;
        if (rear == null) {
            front = null;
        } else {
            rear.next = null;
        }
        size--;
        return data;
    }

    public T peek() {
        if (IsEmpty()) {
            System.out.println("backend.Deque Is Empty ..");
            return null;
        }
        return front.data;
    }

    public T peekLast() {
        if (IsEmpty()) {
            System.out.println("backend.Deque Is Empty ..");
            return null;
        }
        return rear.data;
    }

    public boolean IsEmpty() {
        return this.size == 0;
    }

    public int getSize() {
        return size;
    }
}
