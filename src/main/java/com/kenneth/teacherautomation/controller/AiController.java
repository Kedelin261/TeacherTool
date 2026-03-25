package com.kenneth.teacherautomation.controller;

import com.kenneth.teacherautomation.dto.AiRequest;
import com.kenneth.teacherautomation.dto.AiResponse;
import com.kenneth.teacherautomation.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/generate")
    public AiResponse generate(@RequestBody AiRequest request) {
        String result = aiService.generate(request);
        return new AiResponse(result);
    }
}