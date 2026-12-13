import java.util.LinkedList;
import java.util.Queue;

/**
 * Árbol Binario de Búsqueda (ABB).
 * Propiedad: para cada nodo, los datos del subárbol izquierdo son menores
 * y los del subárbol derecho son mayores. No se admiten duplicados.
 * Tema 4.1.2 Operaciones básicas sobre árboles binarios
 */
public class ArbolBinarioBusqueda {

    private Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // -------------------------------------------------------------------------
    // INSERTAR: se baja comparando hasta encontrar un lugar vacío (null)
    // -------------------------------------------------------------------------
    public void insertar(int dato) {
        raiz = insertar(raiz, dato);
    }

    private Nodo insertar(Nodo actual, int dato) {
        if (actual == null) {
            return new Nodo(dato); // lugar vacío: nuevo nodo
        }
        if (dato < actual.dato) {
            actual.izquierdo = insertar(actual.izquierdo, dato);
        } else if (dato > actual.dato) {
            actual.derecho = insertar(actual.derecho, dato);
        }
        // si dato == actual.dato es duplicado: no se inserta
        return actual;
    }

    // -------------------------------------------------------------------------
    // BUSCAR: en cada comparación se descarta un subárbol completo
    // -------------------------------------------------------------------------
    public boolean buscar(int dato) {
        Nodo actual = raiz;
        while (actual != null) {
            if (dato == actual.dato) {
                return true;
            }
            if (dato < actual.dato) {
                actual = actual.izquierdo; // descarta la derecha
            } else {
                actual = actual.derecho;   // descarta la izquierda
            }
        }
        return false;
    }

    // -------------------------------------------------------------------------
    // RECORRIDOS EN PROFUNDIDAD
    // -------------------------------------------------------------------------
    // Preorden: Raíz -> Izquierdo -> Derecho
    public void preorden() {
        preorden(raiz);
        System.out.println();
    }

    private void preorden(Nodo n) {
        if (n != null) {
            System.out.print(n.dato + " ");
            preorden(n.izquierdo);
            preorden(n.derecho);
        }
    }

    // Inorden: Izquierdo -> Raíz -> Derecho (en un ABB sale ordenado)
    public void inorden() {
        inorden(raiz);
        System.out.println();
    }

    private void inorden(Nodo n) {
        if (n != null) {
            inorden(n.izquierdo);
            System.out.print(n.dato + " ");
            inorden(n.derecho);
        }
    }

    // Postorden: Izquierdo -> Derecho -> Raíz
    public void postorden() {
        postorden(raiz);
        System.out.println();
    }

    private void postorden(Nodo n) {
        if (n != null) {
            postorden(n.izquierdo);
            postorden(n.derecho);
            System.out.print(n.dato + " ");
        }
    }

    // -------------------------------------------------------------------------
    // RECORRIDO POR NIVELES (en amplitud) usando una cola
    // -------------------------------------------------------------------------
    public void porNiveles() {
        if (raiz == null) {
            System.out.println();
            return;
        }
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo n = cola.poll();
            System.out.print(n.dato + " ");
            if (n.izquierdo != null) cola.add(n.izquierdo);
            if (n.derecho != null) cola.add(n.derecho);
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // MÍNIMO y MÁXIMO
    // -------------------------------------------------------------------------
    public int minimo() {
        if (raiz == null)
            throw new IllegalStateException("Árbol vacío");
        Nodo n = raiz;
        // siempre a la izquierda
        while (n.izquierdo != null) n = n.izquierdo;
        return n.dato;
    }

    public int maximo() {
        if (raiz == null)
            throw new IllegalStateException("Árbol vacío");
        Nodo n = raiz;
        // siempre a la derecha
        while (n.derecho != null) n = n.derecho;
        return n.dato;
    }

    // -------------------------------------------------------------------------
    // MEDIDAS DEL ÁRBOL
    // -------------------------------------------------------------------------
    // Altura en niveles (la raíz está en el nivel 1)
    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo n) {
        if (n == null) return 0;
        return 1 + Math.max(altura(n.izquierdo), altura(n.derecho));
    }

    public int contarNodos() {
        return contarNodos(raiz);
    }

    private int contarNodos(Nodo n) {
        if (n == null) return 0;
        return 1 + contarNodos(n.izquierdo) + contarNodos(n.derecho);
    }

    // Hoja = nodo sin hijos
    public int contarHojas() {
        return contarHojas(raiz);
    }

    private int contarHojas(Nodo n) {
        if (n == null) return 0;
        if (n.izquierdo == null && n.derecho == null) return 1;
        return contarHojas(n.izquierdo) + contarHojas(n.derecho);
    }

    // -------------------------------------------------------------------------
    // ELIMINAR: tres casos
    //   1) nodo hoja           -> se quita
    //   2) nodo con un hijo    -> el hijo ocupa su lugar
    //   3) nodo con dos hijos  -> se reemplaza por su sucesor inorden
    //                             (el menor del subárbol derecho)
    // -------------------------------------------------------------------------
    public void eliminar(int dato) {
        raiz = eliminar(raiz, dato);
    }

    private Nodo eliminar(Nodo actual, int dato) {
        if (actual == null) {
            return null; // no se encontró
        }
        if (dato < actual.dato) {
            actual.izquierdo = eliminar(actual.izquierdo, dato);
        } else if (dato > actual.dato) {
            actual.derecho = eliminar(actual.derecho, dato);
        } else {
            // Casos 1 y 2: cero o un hijo
            if (actual.izquierdo == null) return actual.derecho;
            if (actual.derecho == null) return actual.izquierdo;

            // Caso 3: dos hijos
            Nodo sucesor = actual.derecho;
            while (sucesor.izquierdo != null) sucesor = sucesor.izquierdo;
            actual.dato = sucesor.dato; // copiar el sucesor
            // borrar el sucesor de su lugar original
            actual.derecho = eliminar(actual.derecho, sucesor.dato);
        }
        return actual;
    }

    // -------------------------------------------------------------------------
    // Imprime el árbol "acostado" (raíz a la izquierda) para visualizarlo
    // -------------------------------------------------------------------------
    public void imprimir() {
        imprimir(raiz, 0);
    }

    private void imprimir(Nodo n, int nivel) {
        if (n == null) return;
        imprimir(n.derecho, nivel + 1);
        System.out.println("    ".repeat(nivel) + n.dato);
        imprimir(n.izquierdo, nivel + 1);
    }
}