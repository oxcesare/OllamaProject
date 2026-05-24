package com.ai.ollama.OllamaClient.PromptingEngine.Impl;

// ======================================================
// ROUTER AUTOMÁTICO DE PROMPT STRATEGIES
// ======================================================
//
// Esta clase detecta automáticamente qué tipo
// de Prompt Engineering conviene usar según
// la intención de la pregunta del usuario.
//
// El objetivo es automatizar el razonamiento
// del sistema y eliminar la selección manual.
//
// ======================================================

public class PromptStrategyRouter {

    // ======================================================
    // DETECCIÓN AUTOMÁTICA DE STRATEGY
    // ======================================================

    public PromptType detectarTipo(

            String pregunta
    ) {

        String texto =
                pregunta.toLowerCase();

        // ======================================================
        // CHAIN OF THOUGHT
        // ======================================================
        //
        // Ideal para:
        // - matemáticas
        // - lógica
        // - programación
        // - análisis paso a paso
        //
        // ======================================================

        if (

                texto.contains("paso a paso")
                        ||

                        texto.contains("explica")
                        ||

                        texto.contains("analiza")
                        ||

                        texto.contains("algoritmo")
                        ||

                        texto.contains("matemática")
                        ||

                        texto.contains("ecuación")
                        ||

                        texto.contains("programa")
                        ||

                        texto.contains("código")
                        ||

                        texto.contains("resolver")
        ) {

            return PromptType.CHAIN_OF_THOUGHT;
        }

        // ======================================================
        // FEW SHOT
        // ======================================================
        //
        // Ideal para:
        // - ejemplos
        // - aprendizaje
        // - enseñanza
        //
        // ======================================================

        if (

                texto.contains("ejemplo")
                        ||

                        texto.contains("aprende")
                        ||

                        texto.contains("enséñame")
                        ||

                        texto.contains("compara")
                        ||

                        texto.contains("diferencia")
        ) {

            return PromptType.FEW_SHOT;
        }

        // ======================================================
        // ZERO SHOT
        // ======================================================
        //
        // Preguntas simples o generales.
        //
        // ======================================================

        return PromptType.ZERO_SHOT;
    }
}
