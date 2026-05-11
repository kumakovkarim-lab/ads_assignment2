public class QueueStack implements IntQueue {
    private StackArray inBox = new StackArray();
    private StackArray outBox = new StackArray();

    @Override
    public boolean empty() {
        return inBox.empty() && outBox.empty();
    }

    @Override
    public void add(int item) {
        inBox.push(item);
    }

    @Override
    public int peek() {
        shiftStacks();
        return outBox.peek();
    }

    @Override
    public int remove() {
        shiftStacks();
        return outBox.pop();
    }

    private void shiftStacks() {
        if (outBox.empty()) {
            if (inBox.empty()) throw new RuntimeException("Queue is empty");
            while (!inBox.empty()) {
                outBox.push(inBox.pop());
            }
        }
    }
}
