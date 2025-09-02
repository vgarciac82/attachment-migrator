package com.axtel.tools.attachment_migrator.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.ZonedDateTime;

@Data
@Entity
@Table(name = "attachment_migrated_path")
public class AttachmentMigratedPath {

	@Id
	@Column(name = "id_attachment")
	private Long idAttachment;

	@Column(name = "volume_id", nullable = false)
	private String volumeId;

	@Column(name = "relative_path", nullable = false)
	private String relativePath;

	@Column(name = "full_path", nullable = false)
	private String fullPath;

	@Column(name = "original_file_name")
	private String originalFileName;

	@Column(name = "migrated_at")
	private ZonedDateTime migratedAt = ZonedDateTime.now();
}