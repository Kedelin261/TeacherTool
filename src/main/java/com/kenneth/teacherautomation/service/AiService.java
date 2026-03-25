package com.kenneth.teacherautomation.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kenneth.teacherautomation.dto.AiRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AiService {

    @Value("${openai.api-key}")
    private String openAiApiKey;

    @Value("${openai.model}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String generate(AiRequest request) {
        String prompt = buildPrompt(request);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiApiKey);

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("input", prompt);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                "https://api.openai.com/v1/responses",
                HttpMethod.POST,
                entity,
                String.class
        );

        try {
            JsonNode root = objectMapper.readTree(response.getBody());
            JsonNode output = root.path("output");

            StringBuilder finalText = new StringBuilder();

            for (JsonNode item : output) {
                JsonNode contentArray = item.path("content");
                for (JsonNode content : contentArray) {
                    if ("output_text".equals(content.path("type").asText())) {
                        finalText.append(content.path("text").asText());
                    }
                }
            }

            return finalText.toString().isBlank() ? "No output returned." : finalText.toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response: " + e.getMessage(), e);
        }
    }

    private String buildPrompt(AiRequest request) {
        String base = """
                You are an expert teacher assistant platform.
                Generate high-quality output for a teacher.
                Keep the response organized, practical, and classroom-ready.
                Include headings and bullet points where useful.
                """;

        return switch (request.getToolType().toLowerCase()) {
            case "lesson" -> base + """
                    Create a lesson plan using:
                    Subject: %s
                    Grade Level: %s
                    Topic: %s
                    Extra Instructions: %s

                    Include:
                    1. Objective
                    2. Standards alignment
                    3. Materials
                    4. Warm-up
                    5. Direct instruction
                    6. Guided practice
                    7. Independent practice
                    8. Assessment
                    9. Homework
                    """.formatted(request.getSubject(), request.getGradeLevel(), request.getTopic(), request.getInstructions());

            case "assessment" -> base + """
                    Create an assessment using:
                    Subject: %s
                    Grade Level: %s
                    Topic: %s
                    Extra Instructions: %s

                    Include:
                    - multiple choice questions
                    - short response questions
                    - answer key
                    - rubric
                    """.formatted(request.getSubject(), request.getGradeLevel(), request.getTopic(), request.getInstructions());

            case "project" -> base + """
                    Create a classroom project using:
                    Subject: %s
                    Grade Level: %s
                    Topic: %s
                    Extra Instructions: %s

                    Include:
                    - project overview
                    - student directions
                    - deliverables
                    - timeline
                    - rubric
                    """.formatted(request.getSubject(), request.getGradeLevel(), request.getTopic(), request.getInstructions());

            case "email" -> base + """
                    Draft a professional teacher email.
                    Context: %s
                    Topic: %s

                    Give:
                    1. Email subject line
                    2. Full email draft
                    3. Short reply version
                    """.formatted(request.getInstructions(), request.getTopic());

            case "activity" -> base + """
                    Suggest engaging class activities for:
                    Subject: %s
                    Grade Level: %s
                    Topic: %s
                    Extra Instructions: %s

                    Include 5 engaging activities and explain why each works.
                    """.formatted(request.getSubject(), request.getGradeLevel(), request.getTopic(), request.getInstructions());

            case "grading" -> base + """
                    Grade this student submission.
                    Subject: %s
                    Grade Level: %s
                    Assignment Topic: %s
                    Teacher Instructions/Rubric: %s

                    Student Submission:
                    %s

                    Return:
                    - score out of 100
                    - strengths
                    - weaknesses
                    - feedback for student
                    - next steps for improvement
                    """.formatted(
                    request.getSubject(),
                    request.getGradeLevel(),
                    request.getTopic(),
                    request.getInstructions(),
                    request.getStudentSubmission()
            );

            case "research" -> base + """
                    Research classroom/course material for:
                    Subject: %s
                    Grade Level: %s
                    Topic: %s
                    Extra Instructions: %s

                    Return:
                    - concise summary
                    - key concepts
                    - vocabulary terms
                    - recommended teaching points
                    - suggested handout content
                    """.formatted(request.getSubject(), request.getGradeLevel(), request.getTopic(), request.getInstructions());

            default -> "Invalid tool type.";
        };
    }
}