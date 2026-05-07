public class StackQueue implements IntStack{
    private IntQueue q1 = new QueueList();
    private IntQueue q2 = new QueueList();

    @Override
    public boolean empty() {
        return q1.empty();
    }

    @Override
    public int peek() {
        return q1.peek();
    }

    @Override
    public int pop() {
        return q1.remove();
    }

    @Override
    public void push(int item) {
        q2.add(item);
        while (!q1.empty()) {
            q2.add(q1.remove());
        }
        IntQueue temp = q1;
        q1 = q2;
        q2 = temp;
    }

    static void main() {
        StackQueue sq = new StackQueue();
        sq.push(10);
        sq.push(20);
        System.out.println(sq.pop());
    }
}