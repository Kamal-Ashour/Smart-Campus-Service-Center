package backend.Stack;

public class Stack<T> {
    Node<T> top;
    int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println(" backend.Stack Is Empty ");
            return null;
        }
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println(" backend.Stack Is Empty ");
            return null;
        }
        return top.data;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return this.top == null;
    }

}

