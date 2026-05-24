package com.ai.ollama.OllamaClient.PromptingEngine.Impl;

import com.ai.ollama.OllamaClient.Template.PromptBuilder;
import com.ai.ollama.OllamaClient.Template.PromptConfig;

public class PromptingEngineService {

    private final GeneradorPrompt generadorPrompt;
    private final PromptStrategyRouter promptStrategyRouter;
    private final PromptStrategyFactory promptStrategyFactory;

    public PromptingEngineService() {
        this.generadorPrompt = new GeneradorPrompt();
        this.promptStrategyRouter = new PromptStrategyRouter();
        this.promptStrategyFactory = new PromptStrategyFactory();
    }

    public PromptingResult preparar(String pregunta) {
        PromptConfig config = generadorPrompt.generar(pregunta);
        PromptType promptType = promptStrategyRouter.detectarTipo(pregunta);
        PromptStrategy promptStrategy = promptStrategyFactory.crear(promptType);

        String promptFinal = promptStrategy.definirEstructuraPrompt(
                new PromptBuilder()
                        .conRol(config.getRol())
                        .conInstrucciones(config.getInstrucciones())
                        .conEntrada(config.getEntrada())
        );

        return new PromptingResult(config, promptStrategy, promptType, promptFinal);
    }

    public static class PromptingResult {

        private final PromptConfig promptConfig;
        private final PromptStrategy promptStrategy;
        private final PromptType promptType;
        private final String promptFinal;

        public PromptingResult(
                PromptConfig promptConfig,
                PromptStrategy promptStrategy,
                PromptType promptType,
                String promptFinal
        ) {
            this.promptConfig = promptConfig;
            this.promptStrategy = promptStrategy;
            this.promptType = promptType;
            this.promptFinal = promptFinal;
        }

        public PromptConfig getPromptConfig() {
            return promptConfig;
        }

        public PromptStrategy getPromptStrategy() {
            return promptStrategy;
        }

        public PromptType getPromptType() {
            return promptType;
        }

        public String getPromptFinal() {
            return promptFinal;
        }
    }
}

