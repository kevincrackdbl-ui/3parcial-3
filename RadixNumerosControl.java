import java.util.Arrays;

public class RadixNumerosControl {

    public static void lsdSort(String[] a, int w) {
        int n = a.length;
        int R = 256;                        
        String[] aux = new String[n];

        for (int d = w - 1; d >= 0; d--) {
            int[] cuenta = new int[R + 1];
            for (int i = 0; i < n; i++)
                cuenta[a[i].charAt(d) + 1]++;
            for (int r = 0; r < R; r++) 
                cuenta[r + 1] += cuenta[r];
            for (int i = 0; i < n; i++)     
                aux[cuenta[a[i].charAt(d)]++] = a[i];
            for (int i = 0; i < n; i++)
                a[i] = aux[i];
            System.out.println("posicion " + d + " -> " + Arrays.toString(a));
        }
    }

    public static void main(String[] args) {
        // Números de control de 8 caracteres
        String[] control = {
            "22090451", "21090317", "22090118", "23090022",
            "21090560", "22090450", "23090007", "21090318"
        };
        System.out.println("Original: " + Arrays.toString(control));
        lsdSort(control, 8);
        System.out.println("Ordenado: " + Arrays.toString(control));

        // Placas o claves alfanuméricas de longitud fija
        String[] claves = {"ISC-03", "IIA-01", "ISC-01", "IGE-02", "IIA-02"};
        lsdSort(claves, 6);
        System.out.println("Claves ordenadas: " + Arrays.toString(claves));
    }
}
