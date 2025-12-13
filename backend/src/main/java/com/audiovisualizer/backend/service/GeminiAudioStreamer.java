package com.audiovisualizer.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;
import org.springframework.core.io.buffer.DataBuffer;

@Service
public class GeminiAudioStreamer {

    private final WebClient webClient;

    public GeminiAudioStreamer() {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.gemini.example") // replace with real URL
                .build();
    }

    public Mono<String> forwardAudioFlux(Flux<DataBuffer> audioFlux) {
        // placeholder: real implementation depends on Gemini's API (SSE/gRPC/HTTP
        // chunked)
        return Mono.just("not-implemented");
    }
}
