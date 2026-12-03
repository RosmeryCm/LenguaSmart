package com.example.lenguasmart.model;

import java.util.ArrayList;
import java.util.List;

public class DatosEjemplo {

    public static List<Unidad> obtenerUnidades() {

        List<Unidad> lista = new ArrayList<>();

        lista.add(new Unidad(
                "Saludos básicos",
                "Inglés",
                "Aprende a saludar, despedirte y presentarte en inglés.",
                "Básico",
                10
        ));

        lista.add(new Unidad(
                "Números",
                "Inglés",
                "Aprende los números y practica cantidades cotidianas.",
                "Básico",
                15
        ));

        lista.add(new Unidad(
                "Conversación cotidiana",
                "Inglés",
                "Practica preguntas y respuestas frecuentes.",
                "Intermedio",
                15
        ));

        lista.add(new Unidad(
                "Expresiones avanzadas",
                "Inglés",
                "Amplía tu vocabulario con expresiones avanzadas.",
                "Avanzado",
                20
        ));

        lista.add(new Unidad(
                "Colores",
                "Francés",
                "Conoce los colores más utilizados en francés.",
                "Básico",
                12
        ));

        lista.add(new Unidad(
                "La familia",
                "Francés",
                "Aprende vocabulario de los miembros de la familia.",
                "Intermedio",
                10
        ));

        lista.add(new Unidad(
                "Conversación avanzada",
                "Francés",
                "Practica expresiones para comunicar ideas.",
                "Avanzado",
                18
        ));

        lista.add(new Unidad(
                "Frases comunes",
                "Portugués",
                "Practica expresiones utilizadas diariamente.",
                "Básico",
                20
        ));

        lista.add(new Unidad(
                "Conversaciones de viaje",
                "Portugués",
                "Aprende expresiones para comunicarte durante un viaje.",
                "Intermedio",
                16
        ));

        lista.add(new Unidad(
                "Expresiones avanzadas",
                "Portugués",
                "Amplía tu vocabulario y comprende expresiones complejas.",
                "Avanzado",
                18
        ));

        lista.add(new Unidad(
                "Saluti e presentazioni",
                "Italiano",
                "Aprende saludos y expresiones para presentarte.",
                "Básico",
                12
        ));

        lista.add(new Unidad(
                "Numeri e giorni",
                "Italiano",
                "Practica números y días de la semana.",
                "Intermedio",
                16
        ));

        lista.add(new Unidad(
                "Conversazione quotidiana",
                "Italiano",
                "Practica conversaciones cotidianas.",
                "Avanzado",
                18
        ));

        return lista;
    }
}
