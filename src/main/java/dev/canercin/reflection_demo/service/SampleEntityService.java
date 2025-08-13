package dev.canercin.reflection_demo.service;

import dev.canercin.reflection_demo.domain.SampleEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SampleEntityService {
    Optional<SampleEntity> createSampleEntity(String name, String description, Integer sampleNumber);

    Optional<SampleEntity> updateSampleEntity(UUID id, String name, String description, Integer sampleNumber);

    void deleteSampleEntity(UUID id);

    Optional<SampleEntity> findSampleEntityById(UUID id);

    List<SampleEntity> findAllSampleEntities();
}
