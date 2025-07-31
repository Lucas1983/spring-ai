package com.ai.service;


import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class TranscriptService {

  @Value("classpath:audio/sample.mp3")
  private Resource audioFile;

  private final OpenAiAudioTranscriptionModel model;

  public TranscriptService(OpenAiAudioTranscriptionModel model) {
    this.model = model;
  }

  public String transcript() {

	  OpenAiAudioTranscriptionOptions transcriptionOptions = OpenAiAudioTranscriptionOptions.builder()
			  .language("en")
			  .responseFormat(OpenAiAudioApi.TranscriptResponseFormat.JSON)
			  .build();

	  AudioTranscriptionPrompt prompt = new AudioTranscriptionPrompt(audioFile, transcriptionOptions);

	  return model.call(prompt).getResult().getOutput();
  }
}
