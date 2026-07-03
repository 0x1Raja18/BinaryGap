public class BinaryGap {

    public static int binaryGap(int n) {

        int last = -1;
        int maxGap = 0;
        int position = 0;

        while (n > 0) {

            if ((n & 1) == 1) {

                if (last != -1) {
                    maxGap = Math.max(maxGap, position - last);
                }

                last = position;
            }

            position++;
            n >>= 1;
        }

        return maxGap;
    }

    public static void main(String[] args) {

        int n = 22;

        System.out.println(binaryGap(n));
    }
}