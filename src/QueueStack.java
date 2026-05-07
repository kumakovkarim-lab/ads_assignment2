public class QueueStack implements IntQueue{
    private IntStack s1 = new StackArray();
    private IntStack s2 = new StackArray();

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public void add(int item) {
        s1.push(item);
    }

    @Override
    public int peek() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
        return s2.peek();
    }

    @Override
    public int remove() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
        return s2.pop();
    }
}