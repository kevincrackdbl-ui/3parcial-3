import java.util.Arrays;

public class RadixSortDemo {

    private static void countingSortPorDigito(int[] a, int exp) {
        int n = a.length;
        int[] salida = new int[n];
        int[] cuenta = new int[10];               

        for (int i = 0; i < n; i++)                
            cuenta[(a[i] / exp) % 10]++;
        for (int d = 1; d < 10; d++)               
            cuenta[d] += cuenta[d - 1];
        for (int i = n - 1; i >= 0; i--) {          
            int dig = (a[i] / exp) % 10;
            salida[--cuenta[dig]] = a[i];
        }
        System.arraycopy(salida, 0, a, 0, n);      
    }

    // Radix sort LSD para enteros no negativos
    public static void radixSort(int[] a, boolean traza) {
        if (a.length == 0) return;
        int max = Arrays.stream(a).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortPorDigito(a, exp);
            if (traza) System.out.println("exp = " + exp + " -> " + Arrays.toString(a));
        }
    }

    public static void main(String[] args) {
        int[] datos = {329, 457, 657, 839, 436, 720, 355};
        System.out.println("Original: " + Arrays.toString(datos));
        radixSort(datos, true);

        java.util.Random r = new java.util.Random(7);
        for (int k = 0; k < 1000; k++) {
            int[] x = new int[r.nextInt(200)];
            for (int i = 0; i < x.length; i++) x[i] = r.nextInt(1_000_000);
            int[] e = x.clone(); Arrays.sort(e);
            radixSort(x, false);
            if (!Arrays.equals(e, x)) throw new AssertionError("fallo");
        }
        System.out.println("1000 pruebas aleatorias OK");
    }
}
