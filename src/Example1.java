
public class Example1 {
    public static void main(String[] args) {

        LinkedQueue<Integer> qy = new LinkedQueue<>();

        qy.enqueue(5);
        qy.enqueue(10);
        qy.enqueue(15);

        qy.printQueue();

        System.out.println("Removed: " + qy.dequeue());
        qy.printQueue();

        System.out.println("First: " + qy.first());
        System.out.println("Size: " + qy.size());
    }
}
