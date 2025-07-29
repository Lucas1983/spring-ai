package com.ai.controller;

import com.ai.model.Car;
import com.ai.model.Cars;
import com.ai.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CarController {

  private final CarService carService;

  @GetMapping("/chat")
  public Cars chat(@RequestParam(value = "topic") String topic) {
    return carService.chat(topic);
  }
}
