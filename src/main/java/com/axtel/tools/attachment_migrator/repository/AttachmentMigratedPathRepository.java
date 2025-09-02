package com.axtel.tools.attachment_migrator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.axtel.tools.attachment_migrator.model.AttachmentMigratedPath;

public interface AttachmentMigratedPathRepository extends JpaRepository<AttachmentMigratedPath, Long> {

	boolean existsByIdAttachment(Long idAttachment);
}