import java.util.Arrays;

public class ShellSortAlumnos {

    static class Alumno implements Comparable<Alumno> {
        String nombre;
        double promedio;

        Alumno(String nombre, double promedio) {
            this.nombre = nombre;
            this.promedio = promedio;
        }

        @Override
        public int compareTo(Alumno otro) {
            return Double.compare(this.promedio, otro.promedio);
        }

        @Override
        public String toString() {
            return nombre + " (" + promedio + ")";
        }
    }

    public static <T extends Comparable<T>> void shellSort(T[] a) {
        int n = a.length;
        int h = 1;
        while (h < n / 3) h = 3 * h + 1;
        while (h >= 1) {
            for (int i = h; i < n; i++) {
                T temp = a[i];
                int j = i;
                while (j >= h && a[j - h].compareTo(temp) > 0) {
                    a[j] = a[j - h];
                    j -= h;
                }
                a[j] = temp;
            }
            h /= 3;
        }
    }

    public static void main(String[] args) {
        Alumno[] grupo = {
            new Alumno("Ana", 8.5), new Alumno("Luis", 9.2),
            new Alumno("Carmen", 7.8), new Alumno("Jorge", 8.5),
            new Alumno("Sofia", 9.6), new Alumno("Pedro", 6.9),
            new Alumno("Elena", 8.5), new Alumno("Raul", 7.8)
        };

        System.out.println("Original:");
        System.out.println(Arrays.toString(grupo));

        shellSort(grupo);
        System.out.println("Ordenado por promedio (ShellSort):");
        System.out.println(Arrays.toString(grupo));  

        String[] materias = {"Redes", "Bases de Datos", "Estructura de Datos",
                             "Calculo", "Programacion", "Algebra"};
        shellSort(materias);
        System.out.println("Materias en orden alfabetico:");
        System.out.println(Arrays.toString(materias));
    }
}


        


    