package com.ai.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import com.ai.model.Classes;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;

@Component
public class ClassesTools {

  @Value("classpath:data.json")
  private Resource resource;

  private List<Classes> classes;
 
  @Tool(name= "classes-finder", description = "Find all classes")
  public List<Classes> findAllClasses() {
    return classes;
  }

  @PostConstruct
  public void init() {
    ObjectMapper objectMapper = new ObjectMapper();
    try (InputStream inputStream = resource.getInputStream()) {
      this.classes = objectMapper.readValue(inputStream, new TypeReference<>() {});
    } catch (IOException e) {
      throw new RuntimeException("Failed to read classes from JSON file", e);
    }
    System.out.println("ClassesService initialized and ready to use.");
  }

}
