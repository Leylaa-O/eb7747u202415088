package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StorageBookingPersistenceRepository extends JpaRepository<StorageBookingPersistenceEntity, Long> {
    List<StorageBookingPersistenceEntity> id(Long id);
}
