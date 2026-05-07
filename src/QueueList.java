public class QueueList implements IntQueue{
    private IntList list = new IntList();

    @Override
    public boolean empty() {
        return list.isEmpty();
    }

    @Override
    public void add(int item) {
        list.addLast(item);
    }

    @Override
    public int peek() {
        return list.getFirst();
    }

    @Override
    public int remove() {
        return list.removeFirst();
    }

    ///  main method to test the class.
    static void main() {
        QueueList queue = new QueueList();
        queue.add(1);
        queue.add(2);
        System.out.println(queue.remove());
    }
}