package com.worklyze.stomp;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ChatController {

    private final AnnotationRepository annotationRepository;

    public ChatController(AnnotationRepository annotationRepository) {
        this.annotationRepository = annotationRepository;
    }

    @MessageMapping("/annotations.create")
    @SendTo("/topic/annotations.created")
    public Annotation create(Annotation annotation) {
        return annotationRepository.save(annotation);
    }

    @MessageMapping("/annotations.list")
    @SendToUser("/queue/annotations")
    public List<Annotation> list() {
        return annotationRepository.findAll();
    }
}