public class ArrayIntersection {
    public static IntArray intersect(IntArray A, IntArray B) {
        IntArray result = new IntArray();

        for (int i = 0; i < A.size(); i++) {
            int currentItem = A.get(i);
            if (B.indexOf(currentItem) != -1 && result.indexOf(currentItem) == -1) {
                result.add(currentItem);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        IntArray A = new IntArray();
        A.add(1); A.add(2); A.add(3); A.add(2);
        IntArray B = new IntArray();
        B.add(2); B.add(2); B.add(4); B.add(3);

        IntArray result = intersect(A, B);

        System.out.println("Array A: " + A);
        System.out.println("Array B: " + B);
        System.out.println("Intersection: " + result);
    }
}