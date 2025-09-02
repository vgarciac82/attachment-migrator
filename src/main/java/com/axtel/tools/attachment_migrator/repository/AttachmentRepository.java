package com.axtel.tools.attachment_migrator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.axtel.tools.attachment_migrator.model.AttachmentData;

public interface AttachmentRepository extends CrudRepository<AttachmentData, Long> {

	@Query("SELECT a.id FROM AttachmentData a")
	List<Long> findAllAttachmentIds();
}
