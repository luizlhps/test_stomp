package com.worklyze.stomp;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AnnotationRepository extends JpaRepository<Annotation, UUID> {
}
