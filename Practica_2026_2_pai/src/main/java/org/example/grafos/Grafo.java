package org.example.grafos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo implements GrafoIt<String> {

    private Map<String, List<String>> adyacencia;


    public Grafo() {
        this.adyacencia = new HashMap<>();
    }
    @Override
    public boolean agregarVertice(String nodo) {
        return this.adyacencia.putIfAbsent(nodo, new ArrayList<>()) != null;
    }

    @Override
    public boolean agregarArista(String verticeOrigen, String verticeDestino) {
        this.agregarVertice(verticeOrigen);
        this.agregarVertice(verticeDestino);

        return this.adyacencia.get(verticeOrigen).add(verticeDestino)
                && this.adyacencia.get(verticeDestino).add(verticeOrigen);

    }

    @Override
    public boolean eliminarVertice(String vertice2Remove) {
        List<String> relaciones = this.adyacencia.get(vertice2Remove);
        this.adyacencia.remove(vertice2Remove);
        for (String nodo : this.adyacencia.keySet()) {
            if (relaciones.contains(nodo)) {
//            if (this.adyacencia.get(nodo).contains(vertice2Remove)) {
                this.eliminarArista(nodo, vertice2Remove);
            }
        }
        return true;
    }

    @Override
    public boolean eliminarArista(String origen, String destino) {
        return this.adyacencia.get(origen).remove(destino);
    }

    @Override
    public boolean sonAdyacentes(String origen, String destino) {
        return this.adyacencia.get(origen).contains(destino);
    }

    public void imprimirGrafo() {
        for(String vertice: this.adyacencia.keySet()) {
            System.out.println(vertice + ": " + this.adyacencia.get(vertice));
        }
    }

    public static void main(String[] args) {

        Grafo g = new Grafo();
        g.agregarVertice("A");
        g.agregarVertice("B");
        g.agregarVertice("C");
        g.agregarVertice("D");


        g.agregarArista("A", "B");
        g.agregarArista("A", "C");

        g.agregarArista("B", "C");
        g.agregarArista("B", "D");

        g.imprimirGrafo();
        System.out.println("¿Son Adyacentes?: " + g.sonAdyacentes("A", "B"));
        System.out.println("¿Son Adyacentes?: " + g.sonAdyacentes("A", "D"));

    }


}
