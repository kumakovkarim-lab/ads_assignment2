public class StackArray implements IntStack {
    private IntArray array = new IntArray();

    @Override
    public boolean empty() {
        return array.isEmpty();
    }

    @Override
    public int peek() {
        return array.get(array.size() - 1);
    }

    @Override
    public int pop() {
        return array.removeLast();
    }

    @Override
    public void push(int item) {
        array.add(item);
    }

    static void main() {
        StackArray stack = new StackArray();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}