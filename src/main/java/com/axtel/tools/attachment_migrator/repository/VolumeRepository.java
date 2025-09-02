package com.axtel.tools.attachment_migrator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.axtel.tools.attachment_migrator.entity.Volume;

@Repository
public interface VolumeRepository extends JpaRepository<Volume, String> {

	Optional<Volume> findByDiskUnitAndBasePathAndCapacityAndVolumeType(String diskUnit, String basePath,
			String capacity, String volumeType);
}
