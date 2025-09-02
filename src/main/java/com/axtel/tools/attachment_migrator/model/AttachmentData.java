package com.axtel.tools.attachment_migrator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "attachment")
@Data
public class AttachmentData {

	@Id
	@Column(name = "id_attachment")
	private Long id;

	@Column
	private byte[] attachment;

	@Column(name = "file_name", nullable = false)
	private String fileName;

	@Column(name = "file_type", nullable = false)
	private String fileType;

	@Column(name = "file_size", nullable = false)
	private double fileSize;

	@Column(name = "doc_name", nullable = false)
	private String docName;

	@Column(name = "final_user")
	private String finalUser;

	@Override
	public String toString() {
		return "AttachmentData [id=" + id + ", fileName=" + fileName + ", fileType=" + fileType + ", fileSize="
				+ fileSize + ", docName=" + docName + ", finalUser=" + finalUser + "]";
	}

}
