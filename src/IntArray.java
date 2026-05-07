/// A resizable array of integers.
/// It grows internally when items are added and shrinks when items are removed.
public class IntArray {
    /// Internal int[] representation of IntArray.
    private int[] array;
    /// Number of elements in the array.
    private int size;

    ///  Initializes the array with a default size and capacity (e.g. size is 0 and capacity is 4).
    public IntArray(){
        array = new int[4];
        size = 0;
    }

    /// Initializes the array by adding the items from an int[] array.
    public IntArray(int []items){
        this();
        for (int item : items) {
            add(item);
        }
    }

    // Getter for size.
    public int size() {
        return size;
    }

    ///  Returns the item at the index position in the array.
    public int get(int index){
        return array[index];
    }

    ///  Updates the item at index position and returns the old item.
    public int set(int index, int item){
        int old = array[index];
        array[index] = item;
        return old;
    }

    ///  Adds a new item to the array at the end position.
    public void add(int item){
        if (size == array.length) {
            resize(array.length * 2);
        }
        array[size++] = item;
    }

    ///  Inserts a new item to the array at the index position.
    public void addAt(int index, int item){
        if (size == array.length) {
            resize(array.length * 2);
        }
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = item;
        size++;
    }

    /// Removes the item at index i and returns it.
    public int remove(int index){
        int item = array[index];
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
        if (size > 0 && size == array.length / 4) {
            resize(array.length / 2);
        }
        return item;
    }

    /// Removes the first item and returns it.
    public int removeFirst(){
        return remove(0);
    }

    /// Removes the last item and returns it.
    public int removeLast(){
        return remove(size - 1);
    }

    /// Removes the first occurrence of an item and returns whether the item was found.
    public boolean removeItem(int item){
        int index = indexOf(item);
        if (index != -1) {
            remove(index);
            return true;
        }
        return false;
    }

    /// Returns the index of the first occurrence of an item or -1.
    public int indexOf(int item){
        for (int i = 0; i < size; i++) {
            if (array[i] == item) return i;
        }
        return -1;
    }

    public boolean contains(int item) {
        return indexOf(item) != -1;
    }

    /// Returns true if there are no elements in the array.
    public boolean isEmpty(){
        return size == 0;
    }

    private void resize(int capacity) {
        int[] newArray = new int[capacity];
        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }

    /// Returns a string representation of the array, e.g. an array that contains 1,2 and 3 would look as "[1, 2, 3]".
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    ///  main method to test the class.
    static void main(String[] args) {
        IntArray a = new IntArray();
        a.add(5);
        System.out.println(a.size());
        System.out.println(a.get(0));
        System.out.println(a);
    }
}