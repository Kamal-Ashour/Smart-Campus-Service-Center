package backend.PriorityQueue;

public class PriorityQueue<T> {
    Node<T> head;
    int size;

    public PriorityQueue() {
        this.head = null;
        this.size = 0;
    }

    public void add(T item, int pri) {
        Node<T> newNode = new Node<>(item, pri);
        if (head == null || pri < head.priority) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && current.next.priority <= pri) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    public T poll() {
        if (IsEmpty()) {
            System.out.println();
            return null;
        }
        T data = this.head.data;
        head = head.next;
        size--;
        return data;
    }

    public boolean remove(T data) {
        if (IsEmpty()) {
            return false;
        }
        Node<T> current = head;
        Node<T> prev = null;
        while (current != null) {
            if (current.data == data) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public T peek() {
        if (IsEmpty()) {
            System.out.println();
            return null;
        }
        return this.head.data;
    }

    public boolean IsEmpty() {
        return this.head == null;
    }

    public int getSize() {
        return size;
    }
}
