package com.ai.service;

import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.ai.openai.audio.speech.SpeechPrompt;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class SpeachService {

  private final OpenAiAudioSpeechModel model;

  public SpeachService(OpenAiAudioSpeechModel model) {
    this.model = model;
  }

  public ResponseEntity<byte[]> speach() {

	  OpenAiAudioSpeechOptions audioSpeechOptions = OpenAiAudioSpeechOptions.builder()
			  .model("tts-1-hd")
			  .voice(OpenAiAudioApi.SpeechRequest.Voice.CORAL)
			  .responseFormat(OpenAiAudioApi.SpeechRequest.AudioResponseFormat.MP3)
			  .build();

	  SpeechPrompt prompt = new SpeechPrompt("It's a beautiful day to start learning AI", audioSpeechOptions);

	  byte[] result = model.call(prompt).getResult().getOutput();

	  return ResponseEntity.ok().header("Content-Type", "audio/media").body(result);
  }
}
