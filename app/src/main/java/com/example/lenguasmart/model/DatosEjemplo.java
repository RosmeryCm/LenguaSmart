package com.example.lenguasmart.model;

import java.util.ArrayList;
import java.util.List;

public class DatosEjemplo {

    public static List<Unidad> obtenerUnidades() {

        List<Unidad> lista = new ArrayList<>();

        lista.add(new Unidad(
                "Saludos básicos",
                "Inglés",
                "Aprende a saludar y presentarte en inglés.",
                "Básico",
                10
        ));

        lista.add(new Unidad(
                "Números",
                "Inglés",
                "Aprende los números y su pronunciación.",
                "Básico",
                15
        ));

        lista.add(new Unidad(
                "Colores",
                "Francés",
                "Conoce los colores más utilizados.",
                "Básico",
                12
        ));

        lista.add(new Unidad(
                "La familia",
                "Francés",
                "Aprende vocabulario relacionado con la familia.",
                "Intermedio",
                10
        ));

        lista.add(new Unidad(
                "Frases comunes",
                "Portugués",
                "Practica expresiones utilizadas diariamente.",
                "Básico",
                20
        ));

        return lista;
    }
}
