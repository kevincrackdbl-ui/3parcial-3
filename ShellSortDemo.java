import java.util.Arrays;

public class ShellSortDemo {

    public static void shellSortOriginal(int[] a, boolean traza) {
        int n = a.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = a[i];
                int j = i;
                while (j >= gap && a[j - gap] > temp) {
                    a[j] = a[j - gap];
                    j -= gap;
                }
                a[j] = temp;
            }
            if (traza) System.out.println("gap = " + gap + " -> " + Arrays.toString(a));
        }
    }

    public static void shellSortKnuth(int[] a, boolean traza) {
        int n = a.length;
        int h = 1;
        while (h < n / 3) h = 3 * h + 1;
        while (h >= 1) {
            for (int i = h; i < n; i++) {
                for (int j = i; j >= h && a[j] < a[j - h]; j -= h) {
                    int t = a[j]; a[j] = a[j - h]; a[j - h] = t;
                }
            }
            if (traza) System.out.println("h = " + h + " -> " + Arrays.toString(a));
            h /= 3;
        }
    }

    public static void main(String[] args) {
        int[] d = {35, 33, 42, 10, 14,
                   19, 27, 44, 26, 31};
        System.out.println(Arrays.toString(d));
        shellSortOriginal(d.clone(), true);
        shellSortKnuth(d.clone(), true);

        // Prueba aleatoria contra Arrays.sort
        java.util.Random r = new java.util.Random(7);
        for (int k = 0; k < 1000; k++) {
            int[] x = new int[r.nextInt(200)];
            for (int i = 0; i < x.length; i++) x[i] = r.nextInt(2000) - 1000;
            int[] e = x.clone(); Arrays.sort(e);
            int[] a1 = x.clone(); shellSortOriginal(a1, false);
            int[] a2 = x.clone(); shellSortKnuth(a2, false);
            if (!Arrays.equals(e, a1) || !Arrays.equals(e, a2)) throw new AssertionError("fallo");
        }
        System.out.println("1000 pruebas aleatorias OK");
    }
}
