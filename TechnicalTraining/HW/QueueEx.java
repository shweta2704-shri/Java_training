package HW;

import java.util.Scanner;

public class QueueEx {
    static int maxsize = 10;
    static int queue[] = new int[maxsize];
    static int rear = -1, front = 0;

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1.Insert\n2.Delete\n3.Display\n4.Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insert(sc);
                    break;

                case 2:
                    delete();
                    break;

                case 3:
                    display();
                    break;

                case 4:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);
    }

    // INSERT
    static void insert(Scanner s1) {
        if (rear == maxsize - 1) {
            System.out.println("Queue Overflow");
        } else {
            System.out.print("Enter element: ");
            int element = s1.nextInt();
            rear++;
            queue[rear] = element;
            System.out.println("Element inserted");
        }
    }

    // DELETE
    static void delete() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted element: " + queue[front]);
            front++;
        }
    }

    // DISPLAY
    static void display() {
        if (front > rear) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Elements in the queue:");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }
}
