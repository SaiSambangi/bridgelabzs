
package dsa;

public class QueueUsingArray {
    int arr[];
    int front;
    int rear;
    int size;

    QueueUsingArray(int size) {
        this.size = size;
        arr = new int[size];
        front = 0;
        rear = -1;
    }

    void enqueue(int data) {
        if (rear == size - 1) {
            System.out.println("Queue is full");
            return;
        }

        arr[++rear] = data;
    }

    void dequeue() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Removed: " + arr[front++]);
    }

    void peek() {
        if (front > rear) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Front: " + arr[front]);
        }
    }

    void display() {
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        QueueUsingArray queue = new QueueUsingArray(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.peek();
        queue.dequeue();
        queue.display();
    }
}
