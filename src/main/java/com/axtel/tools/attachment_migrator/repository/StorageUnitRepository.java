package com.axtel.tools.attachment_migrator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.axtel.tools.attachment_migrator.entity.StorageUnit;


@Repository
public interface StorageUnitRepository extends JpaRepository<StorageUnit, String> {

	Optional<StorageUnit> findByStatus(Integer status);
}
