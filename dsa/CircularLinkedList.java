
package dsa;

class CNode {
    int data;
    CNode next;

    CNode(int data) {
        this.data = data;
    }
}

public class CircularLinkedList {
    CNode head;

    void insert(int data) {
        CNode newNode = new CNode(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        CNode temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }

    void display() {
        if (head == null) return;

        CNode temp = head;

        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(back to head)");
    }

    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.display();
    }
}
