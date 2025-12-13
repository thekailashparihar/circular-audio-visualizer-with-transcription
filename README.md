# circular-audio-visualizer-with-transcription

This project captures live microphone audio, displays it using a circular audio visualizer, and streams the audio to a backend via WebSockets for real-time AI transcription. It is built using React on the frontend and Spring Boot WebFlux on the backend.

Circular Audio Visualizer with Real-Time Transcription is a full-stack application that captures live microphone audio in the browser, renders a smooth circular audio visualizer using the Web Audio API, and streams audio chunks to a backend service over WebSockets for low-latency speech-to-text processing.
The backend processes the incoming audio using a real-time AI transcription model (Gemini) and streams partial transcripts back to the client.

This project demonstrates real-time audio handling, visual rendering, WebSocket-based streaming, and reactive backend processing.
