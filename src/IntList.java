public class IntList {
    private Node head;
    private int size;

    public IntList() {
        head = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int item) {
        head = new Node(item, head);
        size++;
    }

    public void addLast(int item) {
        if (isEmpty()) {
            addFirst(item);
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(item);
            size++;
        }
    }

    public void add(int index, int item) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (index == 0) {
            addFirst(item);
        } else {
            Node prev = getNode(index - 1);
            prev.next = new Node(item, prev.next);
            size++;
        }
    }

    private Node getNode(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    public int get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return getNode(index).value;
    }

    public int getFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        return head.value;
    }

    public int getLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        return getNode(size - 1).value;
    }

    public int set(int index, int item) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node target = getNode(index);
        int oldVal = target.value;
        target.value = item;
        return oldVal;
    }

    public int indexOf(int item) {
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.value == item) return i;
            current = current.next;
        }
        return -1;
    }

    public int removeFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        int val = head.value;
        head = head.next;
        size--;
        return val;
    }

    public int remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) return removeFirst();

        Node prev = getNode(index - 1);
        int val = prev.next.value;
        prev.next = prev.next.next;
        size--;
        return val;
    }

    public boolean removeItem(int item) {
        int index = indexOf(item);
        if (index != -1) {
            remove(index);
            return true;
        }
        return false;
    }

    public void reverse() {
        Node prev = null;
        Node current = head;
        Node next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        String res = "[";
        Node current = head;
        while (current != null) {
            res += current.value;
            if (current.next != null) res += ", ";
            current = current.next;
        }
        return res + "]";
    }

    static class Node {
        int value;
        Node next;
        Node() {}
        Node(int value) { this.value = value; }
        Node(int value, Node next) { this.value = value; this.next = next; }
    }

    public static void main(String[] args) {
        IntList list = new IntList();
        list.addLast(5);
        list.addLast(10);
        list.addFirst(1);
        System.out.println("Before reverse: " + list); // [1, 5, 10]
        list.reverse();
        System.out.println("After reverse: " + list);  // [10, 5, 1]
    }
}
