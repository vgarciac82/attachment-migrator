package com.axtel.tools.attachment_migrator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.axtel.tools.attachment_migrator.entity.VolumeSequence;

@Repository
public interface VolumeSequenceRepository extends JpaRepository<VolumeSequence, String> {
	Optional<VolumeSequence> findTopByOrderByUpdatedAtDesc();

}
