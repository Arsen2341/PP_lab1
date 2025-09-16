public class LucasNumber {
    private int index;
    private long value;

    public LucasNumber(int index, long value) {
        this.index = index;
        this.value = value;
    }

    public int getIndex() {
        return index;
    }

    public long getValue() {
        return value;
    }
    public boolean isSquare() {
        long sqrt = (long) Math.sqrt(value);
        return sqrt * sqrt == value;
    }
    public static long calculateLucas(int n) {
        if (n == 0) return 2;
        if (n == 1) return 1;

        long a = 2, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    @Override
    public String toString() {
        return "L(" + index + ") = " + value;
    }
}
