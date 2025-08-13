package dev.canercin.reflection_demo.rest;

import dev.canercin.reflection_demo.domain.SampleEntity;
import dev.canercin.reflection_demo.service.SampleEntityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/sample")
public class SampleEntityController {

    private final SampleEntityService sampleEntityService;

    public SampleEntityController(SampleEntityService sampleEntityService) {
        this.sampleEntityService = sampleEntityService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<SampleEntity> createSampleEntity(@RequestBody SampleEntity sampleEntity) {
        Optional<SampleEntity> created = sampleEntityService.createSampleEntity(
                sampleEntity.getName(),
                sampleEntity.getDescription(),
                sampleEntity.getSampleNumber()
        );
        return created.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.badRequest().build());
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<SampleEntity>> getAllSampleEntities() {
        List<SampleEntity> entities = sampleEntityService.findAllSampleEntities();
        return ResponseEntity.ok(entities);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<SampleEntity> getSampleEntityById(@PathVariable UUID id) {
        Optional<SampleEntity> entity = sampleEntityService.findSampleEntityById(id);
        return entity.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<SampleEntity> updateSampleEntity(
            @PathVariable UUID id,
            @RequestBody SampleEntity sampleEntity) {
        Optional<SampleEntity> updated = sampleEntityService.updateSampleEntity(
                id,
                sampleEntity.getName(),
                sampleEntity.getDescription(),
                sampleEntity.getSampleNumber()
        );
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSampleEntity(@PathVariable UUID id) {
        sampleEntityService.deleteSampleEntity(id);
        return ResponseEntity.noContent().build();
    }
}
