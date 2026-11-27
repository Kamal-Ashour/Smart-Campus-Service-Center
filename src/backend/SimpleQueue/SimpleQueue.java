package backend.SimpleQueue;

public class SimpleQueue<T> {
    Node<T> front;
    Node<T> rear;
    int size;

    public SimpleQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (IsEmpty()) {
            this.front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    public T dequeue() {
        if (IsEmpty()) {
            return null;
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T peek() {
        if (IsEmpty()) {
            return null;
        }
        return front.data;
    }

    public void display() {
        if (IsEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        Node<T> temp = front;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);

        if (IsEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            newNode.next = front;
            front = newNode;
        }
        size++;
    }

    public boolean remove(T data) {
        if (IsEmpty()) {
            return false;
        }
        Node<T> current = front;
        Node<T> prev = null;
        while (current != null) {
            if (current.data == data) {
                if (prev == null) {
                    front = current.next;
                } else {
                    prev.next = current.next;
                }
                if (current == rear) {
                    rear = prev;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    public boolean IsEmpty() {
        return this.size == 0;
    }


}

