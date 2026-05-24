package com.ai.ollama.OllamaClient.Context;

import com.ai.ollama.OllamaClient.Strategy.IAStrategy;

public class ModelStrategyFactory {

    public IAStrategy crearLlama3() {
        return new GenericOllamaStrategy("llama3", "Llama3");
    }

    public IAStrategy crearMistral() {
        return new GenericOllamaStrategy("mistral", "Mistral");
    }

    public IAStrategy crearPhi3Mini() {
        return new GenericOllamaStrategy("phi3:mini", "Phi3 Mini");
    }

    public IAStrategy[] crearTodos() {
        return new IAStrategy[]{
                crearLlama3(),
                crearMistral(),
                crearPhi3Mini()
        };
    }
}

