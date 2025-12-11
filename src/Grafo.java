import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {

    private Map <String, List<String>> vertices;

    public Grafo() {
        vertices= new HashMap<>();
    }

    public void agregarVertice(String vertice){
        vertices.putIfAbsent(vertice, new ArrayList<>());
    }

    public void agegarArista(String a1, String a2){
        vertices.get(a1).add(a2);
       // vertices.get(a2).add(a1);
    }

    public List <String> obtenerAdiaciente(String v){
        return vertices.get(v);
    }

    public void imprimir(){
        for (String vertice: vertices.keySet()){
            System.out.print(vertice+" -> ");
            for (String adVertice: vertices.get(vertice)){
                System.out.print(adVertice+ " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Grafo grafo= new Grafo();
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        grafo.agegarArista("A", "B");
        grafo.agegarArista("A", "C");
        grafo.agegarArista("A", "D");
        grafo.agegarArista("B", "D");
        grafo.agegarArista("C", "D");
        grafo.imprimir();
    }
}
