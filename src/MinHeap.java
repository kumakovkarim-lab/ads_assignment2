public class MinHeap implements IntQueue {
    private IntArray array = new IntArray();

    @Override
    public boolean empty() {
        return array.isEmpty();
    }

    @Override
    public void add(int item) {
        array.add(item);
        siftUp(array.size() - 1);
    }

    @Override
    public int peek() {
        return array.get(0);
    }

    @Override
    public int remove() {
        int min = array.get(0);
        int lastItem = array.removeLast();
        if (!array.isEmpty()) {
            array.set(0, lastItem);
            siftDown(0);
        }
        return min;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (array.get(index) >= array.get(parent)) break;
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < array.size() && array.get(left) < array.get(smallest)) smallest = left;
            if (right < array.size() && array.get(right) < array.get(smallest)) smallest = right;

            if (smallest == index) break;
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        int temp = array.get(i);
        array.set(i, array.get(j));
        array.set(j, temp);
    }

    ///  main method to test the class.
    static void main() {
        // test the MinHeap class by using it to sort an array in descending order
        int[] data = {5, 1, 9, 3, 7};
        MinHeap heap = new MinHeap();
        for (int x : data) heap.add(x);

        IntArray sorted = new IntArray();
        while (!heap.empty()) {
            sorted.addAt(0, heap.remove());
        }
        System.out.println(sorted);
    }
}