/* Implement a simple queue using a LinkedList. The queue should have methods to enqueue (add an element to the end),
dequeue (remove an element from the beginning), and peek a(view the first element without removing it).*/
package Lists;
import java.util.LinkedList;

public class B2 {
    private LinkedList<Integer> queue = new LinkedList<>();

    public void enqueue(int value) {
        queue.addLast(value);
        System.out.println("The value has been enqueued: " + value);
        }

    public int dequeue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
            return queue.removeFirst();
        }

    public int peek() {
        if (queue.isEmpty()) {
                System.out.println("Queue is empty.");
                return -1;
        }
            return queue.getFirst();
        }

    public void showQueue() {
            System.out.println("Queue: " + queue);
        }

    public static void main(String[] args) {
        B2 q = new B2();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.showQueue();
        System.out.println("Peek: " + q.peek());
        System.out.println("Dequeued: " + q.dequeue());
        q.showQueue();
        }
    }


