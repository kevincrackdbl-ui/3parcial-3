
public class GrafoMatriz {

    private final String[] nombres;  // nombre de cada vértice
    private final int[][] matriz;
    private final boolean dirigido;

    public GrafoMatriz(String[] nombres, boolean dirigido) {
        this.nombres = nombres;
        this.dirigido = dirigido;
        this.matriz = new int[nombres.length][nombres.length];
    }

    // Busca la posición (fila/columna) de un vértice
    private int indice(String v) {
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equals(v)) return i;
        }
        throw new IllegalArgumentException("No existe el vértice " + v);
    }

    public void agregarArista(String a, String b) {
        int i = indice(a), j = indice(b);
        matriz[i][j] = 1;
        if (!dirigido) matriz[j][i] = 1; // simétrica
    }

    public void eliminarArista(String a, String b) {
        int i = indice(a), j = indice(b);
        matriz[i][j] = 0;
        if (!dirigido) matriz[j][i] = 0;
    }

    // Consultar una arista cuesta O(1): solo se lee una celda
    public boolean existeArista(String a, String b) {
        return matriz[indice(a)][indice(b)] == 1;
    }

    // Grado de salida = suma de la fila
    public int gradoSalida(String v) {
        int i = indice(v), suma = 0;
        for (int j = 0; j < nombres.length; j++) {
            suma += matriz[i][j];
        }
        return suma;
    }

    // Grado de entrada = suma de la columna
    public int gradoEntrada(String v) {
        int j = indice(v), suma = 0;
        for (int i = 0; i < nombres.length; i++) {
            suma += matriz[i][j];
        }
        return suma;
    }

    public void imprimir() {
        System.out.printf("%-5s", "");
        for (String n : nombres) System.out.printf("%-5s", n);
        System.out.println();
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%-5s", nombres[i]);
            for (int j = 0; j < nombres.length; j++) {
                System.out.printf("%-5d", matriz[i][j]);
            }
            System.out.println();
        }
    }
}
