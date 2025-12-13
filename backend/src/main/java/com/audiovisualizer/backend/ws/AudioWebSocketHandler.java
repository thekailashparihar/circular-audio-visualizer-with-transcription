package com.audiovisualizer.backend.ws;

import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketSession;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.core.io.buffer.DataBuffer;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class AudioWebSocketHandler implements WebSocketHandler {

    private final AtomicLong counter = new AtomicLong();

    @Override
    public Mono<Void> handle(WebSocketSession session) {

        return session.receive()
                .flatMap(msg -> {

                    // 🔹 BINARY message (audio chunk)
                    if (msg.getType() == WebSocketMessage.Type.BINARY) {

                        DataBuffer buffer = msg.getPayload();
                        int totalBytes = buffer.readableByteCount();
                        long id = counter.incrementAndGet();

                        System.out.println(
                                "Received BINARY id=" + id + " bytes=" + totalBytes);

                        // ACK back to client
                        return session.send(
                                Mono.just(
                                        session.textMessage(
                                                "ACK_BINARY:" + id + ":" + totalBytes)));
                    }

                    // 🔹 TEXT message
                    else {
                        String text = msg.getPayloadAsText();
                        System.out.println("Received TEXT: " + text);

                        return session.send(
                                Mono.just(
                                        session.textMessage("ECHO:" + text)));
                    }
                })
                .then(); // 🔥 VERY IMPORTANT
    }
}
