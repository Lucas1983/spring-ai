package com.ai.config;

import java.io.File;
import java.nio.file.Paths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class RagConfig {

  private static final Logger log = LoggerFactory.getLogger(RagConfig.class);

  @Value("classpath:/data/models.json")
  private Resource models;

  @Bean
  VectorStore vectorStore(EmbeddingModel embeddingModel) {
    var vectorStore = SimpleVectorStore.builder(embeddingModel).build();
    var vectorStoreFile = getVecorStoreFile();
    if (vectorStoreFile.exists()) {
      vectorStore.load(vectorStoreFile);
      log.info("Vector store loaded from file: {}", vectorStoreFile.getAbsolutePath());
    } else {
      var textReader = new TextReader(models);
      textReader.getCustomMetadata().put("filename", "models.txt");
      var documents = new TokenTextSplitter().split(textReader.get());
      vectorStore.add(documents);
      vectorStore.save(vectorStoreFile);
      log.info("Vector store file does not exist, starting with an empty store.");
    }
    return vectorStore;
  }

  private File getVecorStoreFile() {
    String vectorStoreName = "vector-store.json";
    return Paths.get("src/main/resources/data", vectorStoreName).toFile().getAbsoluteFile();
  }
}
