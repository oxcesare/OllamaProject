package com.ai.ollama.OllamaClient.Context;

import com.ai.ollama.OllamaClient.OllamaClient;
import com.ai.ollama.OllamaClient.Strategy.IAStrategy;
import com.ai.ollama.OllamaClient.Template.PromptBuilder;
import com.ai.ollama.OllamaClient.Template.PromptConfig;

// Estrategia generica para modelos Ollama con comportamiento estandar.
public class GenericOllamaStrategy
        extends BaseStrategy
        implements IAStrategy {

    private final OllamaClient cliente;
    private final String modelId;
    private final String nombreModelo;

    public GenericOllamaStrategy(
            String modelId,
            String nombreModelo
    ) {
        this.cliente = new OllamaClient();
        this.modelId = modelId;
        this.nombreModelo = nombreModelo;
    }

    @Override
    public String generarRespuesta(PromptConfig config) {
        String prompt = new PromptBuilder()
                .conRol(config.getRol())
                .conInstrucciones(config.getInstrucciones())
                .conEntrada(config.getEntrada())
                .build();

        String json = cliente.enviarPeticion(modelId, prompt);
        return extraerRespuesta(json);
    }

    @Override
    public String getNombreModelo() {
        return nombreModelo;
    }
}

