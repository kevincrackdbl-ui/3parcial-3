import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ListaSimple<T> implements Iterable<T> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamano;

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int tamano() {
        return tamano;
    }

    public void insertarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        if (cola == null) {
            cola = cabeza;
        }
        tamano++;
    }

    public void insertarFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamano++;
    }

    public void insertarEn(int pos, T dato) {
        if (pos < 0 || pos > tamano) {
            throw new IndexOutOfBoundsException("Posición inválida");
        }
        if (pos == 0) {
            insertarInicio(dato);
            return;
        }
        if (pos == tamano) {
            insertarFinal(dato);
            return;
        }

        Nodo<T> nuevo = new Nodo<>(dato);
        Nodo<T> actual = cabeza;
        for (int i = 0; i < pos - 1; i++) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        tamano++;
    }

    public T eliminarInicio() {
        if (estaVacia()) {
            throw new NoSuchElementException("La lista está vacía");
        }

        T dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        tamano--;
        if (cabeza == null) {
            cola = null;
        }
        return dato;
    }

    public T eliminarFinal() {
        if (estaVacia()) {
            throw new NoSuchElementException("La lista está vacía");
        }
        if (tamano == 1) {
            return eliminarInicio();
        }

        Nodo<T> penultimo = nodoEn(tamano - 2);
        T dato = cola.dato;
        penultimo.siguiente = null;
        cola = penultimo;
        tamano--;
        return dato;
    }

    public boolean eliminar(T dato) {
        if (estaVacia()) {
            return false;
        }
        if (Objects.equals(cabeza.dato, dato)) {
            eliminarInicio();
            return true;
        }

        Nodo<T> anterior = cabeza;
        while (anterior.siguiente != null
                && !Objects.equals(anterior.siguiente.dato, dato)) {
            anterior = anterior.siguiente;
        }
        if (anterior.siguiente == null) {
            return false;
        }
        if (anterior.siguiente == cola) {
            cola = anterior;
        }
        anterior.siguiente = anterior.siguiente.siguiente;
        tamano--;
        return true;
    }

    public T obtener(int pos) {
        if (pos < 0 || pos >= tamano) {
            throw new IndexOutOfBoundsException("Posición inválida: " + pos);
        }
        return nodoEn(pos).dato;
    }

    public int indiceDe(T dato) {
        int i = 0;
        for (Nodo<T> actual = cabeza; actual != null; actual = actual.siguiente, i++) {
            if (Objects.equals(actual.dato, dato)) {
                return i;
            }
        }
        return -1;
    }

    public boolean contiene(T dato) {
        return indiceDe(dato) != -1;
    }

    public void invertir() {
        Nodo<T> anterior = null;
        Nodo<T> actual = cabeza;
        Nodo<T> siguiente;

        cola = cabeza;
        while (actual != null) {
            siguiente = actual.siguiente;
            actual.siguiente = anterior;
            anterior = actual;
            actual = siguiente;
        }
        cabeza = anterior;
    }

    private Nodo<T> nodoEn(int pos) {
        Nodo<T> actual = cabeza;
        for (int i = 0; i < pos; i++) {
            actual = actual.siguiente;
        }
        return actual;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                if (actual == null) {
                    throw new NoSuchElementException();
                }
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(actual.dato);
            actual = actual.siguiente;
        }
        if (sb.length() > 0) {
            sb.append(" -> ");
        }
        sb.append("null");
        return sb.toString();
    }

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    public static void main(String[] args) {
        ListaSimple<Integer> lista = new ListaSimple<>();
        lista.insertarFinal(20);
        lista.insertarFinal(30);
        lista.insertarInicio(10);
        lista.insertarEn(2, 25);
        System.out.println(lista);

        lista.eliminar(20);
        lista.eliminarFinal();
        System.out.println(lista);

        lista.invertir();
        System.out.println(lista);
        System.out.println(lista.indiceDe(10));
        System.out.println(lista.contiene(99));
        System.out.println(lista.tamano());

        lista.eliminarInicio();
        lista.eliminarFinal();
        System.out.println(lista.estaVacia());
        lista.insertarFinal(7);
        System.out.println(lista);

        ListaSimple<String> nombres = new ListaSimple<>();
        nombres.insertarFinal("Ana");
        nombres.insertarFinal("Luis");
        for (String n : nombres) {
            System.out.println(n);
        }

        try {
            nombres.obtener(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
