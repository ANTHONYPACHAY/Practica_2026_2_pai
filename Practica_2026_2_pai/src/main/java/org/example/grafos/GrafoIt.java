package org.example.grafos;

public interface GrafoIt <T> {
    boolean agregarVertice(T vertice);
    boolean agregarArista(T origen, T destino);

    boolean eliminarVertice(T vertice);
    boolean eliminarArista(T origen, T destino);

    boolean sonAdyacentes(T origen, T destino);

}
