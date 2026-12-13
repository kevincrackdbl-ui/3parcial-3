public class MetodoDeBurbuja {
    public static void ordenarBurbuja(int[] numeros) {
        int comparaciones = 0;
        int intercambios = 0;
        int pasadas = 0;

        for (int i = 0; i < numeros.length - 1; i++) {
            boolean huboIntercambios = false;

            for (int j = 0; j < numeros.length - 1 - i; j++) {
                comparaciones++;
                if (numeros[j] > numeros[j + 1]) {
                    int temporal = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporal;
                    intercambios++;
                    huboIntercambios = true;
                }
            }

            pasadas++;
            System.out.print("Fin de la pasada " + pasadas + ": ");
            imprimir(numeros);

            if (!huboIntercambios) {
                break;
            }
        }

        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Intercambios: " + intercambios);
        System.out.println("Pasadas: " + pasadas);
    }

    public static void imprimir(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(numeros[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numeros = {2, 1, 3, 4, 5};

        System.out.print("Original: ");
        imprimir(numeros);

        ordenarBurbuja(numeros);

        System.out.print("Ordenado: ");
        imprimir(numeros);
    }
}