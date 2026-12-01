package org.example.grafos;

import org.example.poo.persona.Persona;

import java.io.Serializable;

public class GrafoPersona implements GrafoIt<Persona> {

    @Override
    public boolean agregarVertice(Persona vertice) {
        return false;
    }

    @Override
    public boolean agregarArista(Persona origen, Persona destino) {
        return false;
    }

    @Override
    public boolean eliminarVertice(Persona vertice) {
        return false;
    }

    @Override
    public boolean eliminarArista(Persona origen, Persona destino) {
        return false;
    }

    @Override
    public boolean sonAdyacentes(Persona origen, Persona destino) {
        return false;
    }
}
