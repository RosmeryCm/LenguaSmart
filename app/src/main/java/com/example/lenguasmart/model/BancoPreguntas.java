package com.example.lenguasmart.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BancoPreguntas {

    public static List<Pregunta> obtenerPreguntas(String idioma) {

        List<Pregunta> preguntas = new ArrayList<>();

        if (idioma == null) {
            return preguntas;
        }

        switch (idioma.toLowerCase(Locale.ROOT)) {

            case "inglés":
            case "ingles":
                preguntasIngles(preguntas);
                break;

            case "francés":
            case "frances":
                preguntasFrances(preguntas);
                break;

            case "portugués":
            case "portugues":
                preguntasPortugues(preguntas);
                break;

            case "italiano":
                preguntasItaliano(preguntas);
                break;
        }

        return preguntas;
    }

    private static void preguntasIngles(List<Pregunta> p) {

        p.add(new Pregunta(
                "¿Cómo se dice 'Hola' en inglés?",
                new String[]{"Hello", "Goodbye", "Sorry", "Please"},
                0,
                "Hello significa Hola.",
                "Hello"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Gracias' en inglés?",
                new String[]{"Welcome", "Thank you", "Good night", "Bye"},
                1,
                "Thank you significa Gracias.",
                "Thank you"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Good morning'?",
                new String[]{"Buenas noches", "Hasta luego", "Buenos días", "Gracias"},
                2,
                "Good morning significa Buenos días.",
                "Good morning"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Por favor' en inglés?",
                new String[]{"Please", "Sorry", "Welcome", "Goodbye"},
                0,
                "Please significa Por favor.",
                "Please"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Goodbye'?",
                new String[]{"Hola", "Gracias", "Por favor", "Adiós"},
                3,
                "Goodbye significa Adiós.",
                "Goodbye"
        ));
    }

    private static void preguntasFrances(List<Pregunta> p) {

        p.add(new Pregunta(
                "¿Cómo se dice 'Hola' en francés?",
                new String[]{"Merci", "Bonjour", "Bonsoir", "Au revoir"},
                1,
                "Bonjour significa Hola o Buenos días.",
                "Bonjour"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Gracias' en francés?",
                new String[]{"Merci", "Salut", "Oui", "Non"},
                0,
                "Merci significa Gracias.",
                "Merci"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Au revoir'?",
                new String[]{"Hola", "Gracias", "Adiós", "Por favor"},
                2,
                "Au revoir significa Adiós.",
                "Au revoir"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Por favor' en francés?",
                new String[]{"Pardon", "S'il vous plaît", "Bonjour", "Merci"},
                1,
                "S'il vous plaît significa Por favor.",
                "S'il vous plaît"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Bonsoir'?",
                new String[]{"Buenas tardes o noches", "Buenos días", "Gracias", "Hasta mañana"},
                0,
                "Bonsoir es un saludo que se utiliza por la tarde o noche.",
                "Bonsoir"
        ));
    }

    private static void preguntasPortugues(List<Pregunta> p) {

        p.add(new Pregunta(
                "¿Cómo se dice 'Hola' en portugués?",
                new String[]{"Tchau", "Obrigado", "Olá", "Por favor"},
                2,
                "Olá significa Hola.",
                "Olá"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Gracias' en portugués?",
                new String[]{"Obrigado", "Adeus", "Bom dia", "Desculpe"},
                0,
                "Obrigado es Gracias cuando lo expresa un hombre; obrigada cuando lo expresa una mujer.",
                "Obrigado"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Boa noite'?",
                new String[]{"Buenos días", "Buenas noches", "Hasta luego", "Gracias"},
                1,
                "Boa noite significa Buenas noches.",
                "Boa noite"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Por favor' en portugués?",
                new String[]{"Olá", "Tchau", "Por favor", "Obrigado"},
                2,
                "Por favor se escribe igual en portugués.",
                "Por favor"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Tchau'?",
                new String[]{"Adiós", "Hola", "Gracias", "Buenos días"},
                0,
                "Tchau es una expresión informal para despedirse.",
                "Tchau"
        ));
    }

    private static void preguntasItaliano(List<Pregunta> p) {

        p.add(new Pregunta(
                "¿Cómo se dice 'Hola' en italiano?",
                new String[]{"Grazie", "Ciao", "Arrivederci", "Scusa"},
                1,
                "Ciao significa Hola y también puede utilizarse al despedirse.",
                "Ciao"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Gracias' en italiano?",
                new String[]{"Prego", "Ciao", "Grazie", "Buonanotte"},
                2,
                "Grazie significa Gracias.",
                "Grazie"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Buongiorno'?",
                new String[]{"Buenas noches", "Buenos días", "Adiós", "Por favor"},
                1,
                "Buongiorno significa Buenos días.",
                "Buongiorno"
        ));

        p.add(new Pregunta(
                "¿Cómo se dice 'Por favor' en italiano?",
                new String[]{"Per favore", "Grazie", "Ciao", "Arrivederci"},
                0,
                "Per favore significa Por favor.",
                "Per favore"
        ));

        p.add(new Pregunta(
                "¿Qué significa 'Arrivederci'?",
                new String[]{"Gracias", "Hola", "Hasta luego o adiós", "Buenos días"},
                2,
                "Arrivederci es una expresión de despedida.",
                "Arrivederci"
        ));
    }
}
