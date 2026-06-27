package com.nutriflow.nutriflow_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.Map;
import java.util.List;

@Service
public class GeminiService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String analizarImagen(MultipartFile imagen) throws Exception {
        try {
            String base64 = Base64.getEncoder().encodeToString(imagen.getBytes());
            String mimeType = imagen.getContentType();

            String url = "https://api.openai.com/v1/responses";

            Map<String, Object> textContent = Map.of(
                    "type", "input_text",
                    "text", "Analiza esta imagen de comida. Responde SOLO en este formato JSON exacto sin markdown: {\"tipoComida\":\"nombre del plato\",\"caloriasEstimadas\":500,\"proteinas\":30,\"carbohidratos\":60,\"grasas\":15}"
            );

            Map<String, Object> imageContent = Map.of(
                    "type", "input_image",
                    "image_url", "data:" + mimeType + ";base64," + base64
            );

            Map<String, Object> userInput = Map.of(
                    "role", "user",
                    "content", List.of(textContent, imageContent)
            );

            Map<String, Object> body = Map.of(
                    "model", "gpt-4.1-mini",
                    "input", List.of(userInput),
                    "max_output_tokens", 200
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            System.out.println("Llamando a OpenAI Responses API...");

            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

            System.out.println("Respuesta status: " + response.getStatusCode());

            List<Map> output = (List<Map>) response.getBody().get("output");
            if (output == null || output.isEmpty()) {
                throw new RuntimeException("No se recibió contenido del modelo");
            }
            Map firstOutput = output.get(0);
            List<Map> content = (List<Map>) firstOutput.get("content");
            if (content == null || content.isEmpty()) {
                throw new RuntimeException("Respuesta del modelo sin contenido");
            }
            return (String) content.get(0).get("text");

        } catch (Exception e) {
            System.out.println("ERROR en OpenAI: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}