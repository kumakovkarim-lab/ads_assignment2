public class IntList {
    private Node head;
    private int size;

    public IntList(){
        head = null;
    }

    /// Returns the number of items in the list.
    public int size(){
        return size;
    }

    /// Returns true if the list has no items.
    boolean isEmpty(){
        return size == 0;
    }

    /// Inserts the specified item at the beginning of this list.
    public void addFirst(int item){
        head = new Node(item, head);
        size++;
    }

    /// Appends the specified item to the end of this list.
    public void addLast(int item){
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

    /// Inserts the specified item at the specified position in this list.
    void add(int index, int item){
        if (index == 0) {
            addFirst(item);
        } else {
            Node prev = getNode(index - 1);
            prev.next = new Node(item, prev.next);
            size++;
        }
    }

    /// Returns the item at the specified position in this list.
    public int get(int index){
        return getNode(index).value;
    }

    /// Returns the first item in this list.
    public int getFirst(){
        return head.value;
    }

    /// Returns the last item in this list.
    public int getLast(){
        return getNode(size - 1).value;
    }

    /// Replaces the item at the specified position in this list with the specified item.
    public int set(int index, int item){
        Node node = getNode(index);
        int old = node.value;
        node.value = item;
        return old;
    }

    /// Returns the index of the first occurrence of the specified item in this list, or -1 if this list does not contain the item.
    public int indexOf(int item){
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.value == item) return i;
            current = current.next;
        }
        return -1;
    }

    /// Removes the item at the specified position in this list.
    public int remove(int index){
        if (index == 0) return removeFirst();
        Node prev = getNode(index - 1);
        int val = prev.next.value;
        prev.next = prev.next.next;
        size--;
        return val;
    }

    /// Removes the first occurrence of the specified item from this list, if it is present.
    public boolean removeItem(int item){
        int index = indexOf(item);
        if (index != -1) {
            remove(index);
            return true;
        }
        return false;
    }

    /// Removes and returns the first item from this list.
    public int removeFirst(){
        int val = head.value;
        head = head.next;
        size--;
        return val;
    }

    /// Reverses the list in place.
    public void reverse(){
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    private Node getNode(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        return sb.append("]").toString();
    }

    // Internal class that represent a list node.
    static class Node {
        int value;
        Node next;
        Node() {}
        Node(int value) { this.value = value; }
        Node(int value, Node next) { this.value = value; this.next = next; }
    }

    /// main method to test the class.
    static void main() {
        IntList list = new IntList();
        list.addLast(5);
        System.out.println(list);
    }
}