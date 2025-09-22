package com.ai;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.evaluation.FactCheckingEvaluator;
import org.springframework.ai.document.Document;
import org.springframework.ai.evaluation.EvaluationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.ollama.OllamaContainer;

@SpringBootTest
@Testcontainers
public class EvaluationTest {

  private static final String OLLAMA_IMAGE = "ollama/ollama:latest";

  @Container
  @ServiceConnection("localhost:11434")
  static final OllamaContainer ollamaContainer = new OllamaContainer(OLLAMA_IMAGE);

  private FactCheckingEvaluator evaluator;

  @BeforeEach
  public void setUp(@Autowired ChatClient.Builder clientBuilder) {
    evaluator = new FactCheckingEvaluator(clientBuilder);
  }

  @Test
  public void testEvaluation() {
    var context =
        "The Eiffel Tower is a wrought-iron lattice tower in Paris, France. "
            + "Built for the 1889 World’s Fair, it stands 330 m (1,083 ft) tall and is one of the most recognizable landmarks in the world. "
            + "Originally criticized, it has become a global symbol of France and a major tourist attraction with observation decks offering panoramic views of Paris.";

    var claim = "The Eiffel Tower is located in Paris.";

    EvaluationRequest request = new EvaluationRequest("", List.of(new Document(context)), claim);

    var result = evaluator.evaluate(request);

    Assertions.assertTrue(result.isPass());
  }
}
