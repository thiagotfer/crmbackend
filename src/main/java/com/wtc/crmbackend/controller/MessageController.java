package com.wtc.crmbackend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wtc.crmbackend.model.AuditLog;
import com.wtc.crmbackend.model.Message;
import com.wtc.crmbackend.repository.AuditLogRepository;
import com.wtc.crmbackend.repository.ConversationRepository;
import com.wtc.crmbackend.repository.MessageRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/messages")
@CrossOrigin("*")
public class MessageController {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public MessageController(
            MessageRepository messageRepository,
            ConversationRepository conversationRepository,
            AuditLogRepository auditLogRepository
    ) {
        this.messageRepository = messageRepository;
        this.conversationRepository = conversationRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @GetMapping("/conversation/{conversationId}")
    public List<Message> getByConversation(@PathVariable String conversationId) {
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId);
    }

    @PostMapping
    public Message create(@RequestBody Message message, HttpServletRequest request) throws Exception {
        if (message.getType() == null || message.getType().isBlank()) {
            message.setType("TEXT");
        }

        if (message.getCreatedAt() == null) {
            message.setCreatedAt(LocalDateTime.now());
        }

        Message saved = messageRepository.save(message);

        conversationRepository.findById(message.getConversationId()).ifPresent(conversation -> {
            conversation.setLastMessage(message.getContent());
            conversationRepository.save(conversation);
        });

        AuditLog log = new AuditLog();
        log.setAction("MESSAGE_CREATED");
        log.setRoute("/messages");
        log.setMethod("POST");
        log.setIp(request.getRemoteAddr());
        log.setBody("Mensagem criada: " + saved.getContent());
        log.setCreatedAt(LocalDateTime.now());

        auditLogRepository.save(log);

        return saved;
    }
}