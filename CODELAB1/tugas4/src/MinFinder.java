public class MinFinder {
    // Fungsi untuk mencari nilai minimum dari 3 bilangan
    public static int findMin(int a, int b, int c) {
        if (a <= b && a <= c) {
            return a;
        } else if (b <= a && b <= c) {
            return b;
        } else {
            return c;
        }
    }

    // Main method untuk mengetes skenario
    public static void main(String[] args) {
        // Skenario 1: a=1, b=2, c=3 → min = 1
        int result1 = findMin(1, 2, 3);
        System.out.println("Skenario 1 (1,2,3): " + result1);

        // Skenario 2: a=-1, b=-2, c=-3 → min = -3
        int result2 = findMin(-1, -2, -3);
        System.out.println("Skenario 2 (-1,-2,-3): " + result2);

        // Skenario 3: a=0, b=0, c=1 → min = 0
        int result3 = findMin(0, 0, 1);
        System.out.println("Skenario 3 (0,0,1): " + result3);
    }
}
