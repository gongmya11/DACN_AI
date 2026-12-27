package vn.gearshop.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import vn.gearshop.backend.dto.request.ChatbotRequest;
import vn.gearshop.backend.dto.response.ChatbotResponse;
import vn.gearshop.backend.service.ChatbotService;

@RestController
@RequestMapping("/api/chatbot")
@CrossOrigin(origins = "*")
public class ChatbotController {

    @Autowired
    private ChatbotService chatbotService;

    @PostMapping("/message")
    public ChatbotResponse handleMessage(@RequestBody ChatbotRequest request) {
        return chatbotService.processMessage(request);
    }
}
