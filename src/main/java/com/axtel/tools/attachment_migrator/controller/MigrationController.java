package com.axtel.tools.attachment_migrator.controller;

import java.io.IOException;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.axtel.tools.attachment_migrator.service.AttachmentMigratorService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class MigrationController {

	private static final Logger log = LoggerFactory.getLogger(MigrationController.class);
	@Autowired
	AttachmentMigratorService migrator;

	@GetMapping(path = "/download")
	public void download(HttpServletResponse response) throws SQLException, IOException {

		log.info("Iniciando: " + 1);
		migrator.migrateAll();
	}
}
