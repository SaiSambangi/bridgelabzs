
package dsa;

public class StackUsingArray {
    int arr[];
    int top;
    int size;

    StackUsingArray(int size) {
        this.size = size;
        arr = new int[size];
        top = -1;
    }

    void push(int data) {
        if (top == size - 1) {
            System.out.println("Stack is full");
            return;
        }

        arr[++top] = data;
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Removed: " + arr[top--]);
    }

    void peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top: " + arr[top]);
        }
    }

    void display() {
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        StackUsingArray stack = new StackUsingArray(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.peek();
        stack.pop();
        stack.display();
    }
}
