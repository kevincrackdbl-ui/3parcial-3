import java.util.Arrays;

public class OrdenarFechas {

    record Fecha(int dia, int mes, int anio) {
        public String toString() { return String.format("%02d/%02d/%d", dia, mes, anio); }
    }

    interface Clave { int de(Fecha f); }

    static Fecha[] countingSort(Fecha[] a, Clave clave, int min, int max) {
        int[] cuenta = new int[max - min + 2];
        for (Fecha f : a) cuenta[clave.de(f) - min + 1]++;
        for (int i = 1; i < cuenta.length; i++) cuenta[i] += cuenta[i - 1];
        Fecha[] salida = new Fecha[a.length];
        for (Fecha f : a) salida[cuenta[clave.de(f) - min]++] = f;
        return salida;
    }

    public static void main(String[] args) {
        Fecha[] f = {
            new Fecha(15, 3, 2024), new Fecha(2, 11, 2023), new Fecha(15, 1, 2024),
            new Fecha(28, 3, 2023), new Fecha(2, 3, 2024), new Fecha(9, 11, 2023)
        };
        f = countingSort(f, Fecha::dia, 1, 31);
        f = countingSort(f, Fecha::mes, 1, 12);
        f = countingSort(f, Fecha::anio, 2000, 2030);
        System.out.println(Arrays.toString(f));
    }
}
