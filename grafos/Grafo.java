import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Grafo {

    private final Map<String, List<String>> adyacencia =
            new LinkedHashMap<>();

    public void agregarVertice(String v) {
        adyacencia.putIfAbsent(v, new ArrayList<>());
    }

    public void agregarArista(String a, String b) {
        agregarVertice(a);
        agregarVertice(b);
        if (!existeArista(a, b)) {
            adyacencia.get(a).add(b);
            adyacencia.get(b).add(a); 
        }
    }

    public boolean existeArista(String a, String b) {
        List<String> vecinos = adyacencia.get(a);
        return vecinos != null && vecinos.contains(b);
    }

    public List<String> vecinos(String v) {
        return adyacencia.getOrDefault(v, new ArrayList<>());
    }

    public int grado(String v) {
        return vecinos(v).size();
    }

    public int numVertices() {
        return adyacencia.size();
    }

    public int numAristas() {
        int suma = 0;
        for (List<String> vecinos : adyacencia.values()) {
            suma += vecinos.size();
        }
        return suma / 2;
    }

    public void eliminarArista(String a, String b) {
        if (adyacencia.containsKey(a)) adyacencia.get(a).remove(b);
        if (adyacencia.containsKey(b)) adyacencia.get(b).remove(a);
    }

    public void eliminarVertice(String v) {
        for (String w : vecinos(v)) {
            adyacencia.get(w).remove(v); 
        }
        adyacencia.remove(v);
    }

    public List<String> bfs(String inicio) {
        List<String> orden = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();
        visitados.add(inicio);
        cola.add(inicio);
        while (!cola.isEmpty()) {
            String v = cola.poll();
            orden.add(v);
            for (String w : vecinos(v)) {
                if (!visitados.contains(w)) {
                    visitados.add(w);
                    cola.add(w);
                }
            }
        }
        return orden;
    }

    public List<String> dfs(String inicio) {
        List<String> orden = new ArrayList<>();
        dfs(inicio, new HashSet<>(), orden);
        return orden;
    }

    private void dfs(String v, Set<String> visitados, List<String> orden) {
        visitados.add(v);
        orden.add(v);
        for (String w : vecinos(v)) {
            if (!visitados.contains(w)) {
                dfs(w, visitados, orden);
            }
        }
    }

    public List<String> caminoMasCorto(String origen, String destino) {
        Map<String, String> padre = new HashMap<>();
        Queue<String> cola = new LinkedList<>();
        padre.put(origen, null);
        cola.add(origen);
        while (!cola.isEmpty()) {
            String v = cola.poll();
            if (v.equals(destino)) break;
            for (String w : vecinos(v)) {
                if (!padre.containsKey(w)) {
                    padre.put(w, v);  
                    cola.add(w);
                }
            }
        }
        LinkedList<String> camino = new LinkedList<>();
        if (!padre.containsKey(destino)) return camino;  
        for (String v = destino; v != null; v = padre.get(v)) {
            camino.addFirst(v);  
        }
        return camino;
    }

    public void imprimir() {
        for (Map.Entry<String, List<String>> e : adyacencia.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}