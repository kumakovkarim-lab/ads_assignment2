public class IntArray {

    private int[] array;
    private int size;

    public IntArray(){
        array = new int[4];
        size = 0;
    }

    public IntArray(int []items){
        this();
        for (int item : items) {
            add(item);
        }
    }

    public int size() {
        return size;
    }

    private void ensureCapacity() {
        if (size == array.length) {
            int[] newArray = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
    }

    public int get(int index){
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return array[index];
    }

    public int set(int index, int item){
        if (index < 0|| index >= size) throw new IndexOutOfBoundsException();
        int ildItem = array[index];
        array[index] = item;
        return item;
    }

    public void add(int item){
        ensureCapacity();
        array[size++] = item;
    }

    public void addAt(int index, int item){
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        ensureCapacity();
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = item;
        size++;
    }

    public int remove(int index){
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        int removedItem = array[index];
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
        return removedItem;
    }

    public int removeFirst() {
        return remove(0);
    }

    public int removeLast() {
        return remove(size - 1);
    }

    public boolean removeItem(int item){
        int index = indexOf(item);
        if (index != -1) {
            remove(index);
            return true;
        }
        return false;
    }

    public int indexOf(int item){
        for (int i = 0; i < size; i++) {
            if (array[i] == item) return i;
        }
        return -1;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    @Override
    public String toString() {
        if (size == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    static void main(String[] args) {
        IntArray a = new IntArray();
        a.add(5);
        a.add(10);
        a.addAt(1, 7);
        System.out.println("Size: " + a.size());
        System.out.println("Element at 0: " + a.get(0));
        System.out.println("Full array: " + a);
        a.remove(1);
        System.out.println("After remove: " + a);
    }
}
