# Refactor del PromptingEngine (rama actual)

## Objetivo

Centralizar la seleccion del tipo de prompt en el enrutador de intenciones y dejar un unico punto de entrada para preparar el prompt.

## Cambios implementados

- Se agrego `PromptType` como enum para representar el tipo de prompt detectado.
- `PromptStrategyRouter` ahora solo analiza la pregunta y retorna `PromptType`.
- Se agrego `PromptStrategyFactory` para resolver la estrategia concreta a partir de `PromptType`.
- Se agrego `PromptingEngineService` como fachada del flujo completo de prompting.
- `Main` fue simplificado para consumir el flujo desde `PromptingEngineService`.
- Se agrego una estrategia generica de modelos Ollama para reducir duplicacion de clases concretas por modelo.
- Se agrego una fabrica de modelos para centralizar la creacion de `IAStrategy`.

## Nuevo flujo

1. `Main` recibe la pregunta.
2. `PromptingEngineService.preparar(...)` coordina el proceso.
3. `GeneradorPrompt` construye `PromptConfig` base.
4. `PromptStrategyRouter` detecta el `PromptType`.
5. `PromptStrategyFactory` devuelve la `PromptStrategy` concreta.
6. Se construye `promptFinal` y se retorna un `PromptingResult`.

## Archivos nuevos

- `src/main/java/com/ai/ollama/OllamaClient/PromptingEngine/Impl/PromptType.java`
- `src/main/java/com/ai/ollama/OllamaClient/PromptingEngine/Impl/PromptStrategyFactory.java`
- `src/main/java/com/ai/ollama/OllamaClient/PromptingEngine/Impl/PromptingEngineService.java`
- `src/main/java/com/ai/ollama/OllamaClient/Context/GenericOllamaStrategy.java`
- `src/main/java/com/ai/ollama/OllamaClient/Context/ModelStrategyFactory.java`

## Archivos modificados

- `src/main/java/com/ai/ollama/OllamaClient/PromptingEngine/Impl/PromptStrategyRouter.java`
- `src/main/java/com/ai/ollama/OllamaClient/main/Main.java`

## Ajuste de arquitectura en modelos

- `Main` ya no instancia `Llama3Strategy`, `MistralStrategy` o `Phi3Strategy` directamente.
- `ModelStrategyFactory` centraliza la creacion de estrategias para cada modelo.
- `GenericOllamaStrategy` concentra la logica comun (`PromptBuilder` + llamada a Ollama + `extraerRespuesta`).
- Se mantiene `IAStrategy` como contrato para conservar polimorfismo y extensibilidad.


Se marcaron las clases Llama3Strategy, MistralStrategy y Phi3Strategy como @Deprecated 
para dejar oficialmente un solo camino de implementación.

## Verificacion rapida

Se valido compilacion con Maven:

```bash
cd "/Users/cesarruiz/IdeaProjects/OllamaProject_Team_1_Fork"
mvn -q -DskipTests compile
```

## Nota tecnica

Esta refactorizacion mejora la orquestacion y el desacoplamiento del PromptingEngine.
