public class ArrayIntersection {
    /// Returns array intersection of two arrays.
    public static IntArray intersect(IntArray A, IntArray B) {
        IntArray result = new IntArray();
        for (int i = 0; i < A.size(); i++) {
            int element = A.get(i);
            if (B.contains(element) && !result.contains(element)) {
                result.add(element);
            }
        }
        return result;
    }

    /// main methods that tests the class.
    static void main() {
        IntArray A = new IntArray();
        IntArray B = new IntArray();
    }
}