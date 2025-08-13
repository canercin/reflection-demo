package dev.canercin.reflection_demo.service.impl;

import dev.canercin.reflection_demo.domain.SampleEntity;
import dev.canercin.reflection_demo.repo.SampleEntityRepository;
import dev.canercin.reflection_demo.service.SampleEntityService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SampleEntityServiceImpl implements SampleEntityService {

    private final SampleEntityRepository sampleEntityRepository;

    public SampleEntityServiceImpl(SampleEntityRepository sampleEntityRepository) {
        this.sampleEntityRepository = sampleEntityRepository;
    }

    @Override
    public Optional<SampleEntity> createSampleEntity(String name, String description, Integer sampleNumber) {
        SampleEntity sampleEntity = new SampleEntity();
        sampleEntity.setName(name);
        sampleEntity.setDescription(description);
        sampleEntity.setSampleNumber(sampleNumber);

        SampleEntity savedEntity = sampleEntityRepository.save(sampleEntity);
        return Optional.of(savedEntity);
    }

    @Override
    public Optional<SampleEntity> updateSampleEntity(UUID id, String name, String description, Integer sampleNumber) {
        Optional<SampleEntity> optionalEntity = sampleEntityRepository.findById(id);
        if (optionalEntity.isPresent()) {
            SampleEntity sampleEntity = optionalEntity.get();
            sampleEntity.setName(name);
            sampleEntity.setDescription(description);
            sampleEntity.setSampleNumber(sampleNumber);

            SampleEntity updatedEntity = sampleEntityRepository.save(sampleEntity);
            return Optional.of(updatedEntity);
        }
        return Optional.empty();
    }

    @Override
    public void deleteSampleEntity(UUID id) {
        sampleEntityRepository.deleteById(id);
    }

    @Override
    public Optional<SampleEntity> findSampleEntityById(UUID id) {
        return sampleEntityRepository.findById(id);
    }

    @Override
    public List<SampleEntity> findAllSampleEntities() {
        return sampleEntityRepository.findAll();
    }
}
