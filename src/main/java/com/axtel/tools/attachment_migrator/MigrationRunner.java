package com.axtel.tools.attachment_migrator;

import org.springframework.stereotype.Component;

import com.axtel.tools.attachment_migrator.service.AttachmentMigratorService;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

//@Component
//@RequiredArgsConstructor
@Slf4j
public class MigrationRunner {

//	private final AttachmentMigratorService migratorService;

	@PostConstruct
	public void runMigration() {
		try {
			log.info("Iniciando migración de attachments...");
//			migratorService.migrateAll();
			log.info("Migración finalizada.");
		} catch (Exception e) {
			log.error("Error durante la migración: ", e);
		}
	}
}
