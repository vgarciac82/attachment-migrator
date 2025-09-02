package com.axtel.tools.attachment_migrator.service;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Service;

import com.axtel.tools.attachment_migrator.dto.VolumePathInfo;
import com.axtel.tools.attachment_migrator.model.AttachmentData;
import com.axtel.tools.attachment_migrator.model.AttachmentMigratedPath;
import com.axtel.tools.attachment_migrator.repository.AttachmentMigratedPathRepository;
import com.axtel.tools.attachment_migrator.repository.AttachmentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttachmentMigratorService {

	private final AttachmentRepository attachmentRepository;
	private final AttachmentMigratedPathRepository pathRepository;
	private final VolumePathService volumePathService;

	private static final int THREAD_COUNT = 4;

	public void migrateAll() {

		List<Long> idList = attachmentRepository.findAllAttachmentIds();

		for (Long idAtt : idList) {
			if (pathRepository.existsById(idAtt)) {
				log.info("El attachment con ID: " + idAtt + " ya existe. No se migra");
				continue;
			} else {
				try {

					log.info("El attachment con ID: " + idAtt + " se migrara");
					AttachmentData attachment = attachmentRepository.findById(idAtt).orElseThrow();
					VolumePathInfo info = volumePathService.getNextAvailablePath();
					log.info("Guardando: " + attachment.getFileName() + " en " + info);

					Files.write(Paths.get(info.getFullPath()), attachment.getAttachment());
					AttachmentMigratedPath path = new AttachmentMigratedPath();
					path.setIdAttachment(idAtt);
					path.setVolumeId(info.getVolume());
					path.setRelativePath(info.getRelativePath());
					path.setFullPath(info.getFullPath());
					path.setOriginalFileName(attachment.getFileName());
					pathRepository.save(path);
					log.info("Migrado attachment {} a {}", idAtt, info.getFullPath());
				} catch (Exception e) {
					log.error("Error migrando attachment {}: {}", idAtt, e.getMessage());
				}
			}

		}

		log.info("Migración completa");
	}

	private void migrateSingle(AttachmentData data) {
		/*
		 * Long id = data.getId();
		 */
	}
}
