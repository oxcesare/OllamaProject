package com.ai.ollama.OllamaClient.PromptingEngine.Impl;

import java.util.EnumMap;
import java.util.Map;

public class PromptStrategyFactory {

    private final Map<PromptType, PromptStrategy> strategies;

    public PromptStrategyFactory() {
        this.strategies = new EnumMap<>(PromptType.class);
        strategies.put(PromptType.CHAIN_OF_THOUGHT, new ChainOfThoughtPromptStrategy());
        strategies.put(PromptType.FEW_SHOT, new FewShotPromptStrategy());
        strategies.put(PromptType.ZERO_SHOT, new ZeroShotPromptStrategy());
    }

    public PromptStrategy crear(PromptType promptType) {
        PromptStrategy strategy = strategies.get(promptType);
        if (strategy == null) {
            return strategies.get(PromptType.ZERO_SHOT);
        }
        return strategy;
    }
}

