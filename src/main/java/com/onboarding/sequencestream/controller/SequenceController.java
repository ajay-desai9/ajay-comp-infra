package com.onboarding.sequencestream.controller;

import com.onboarding.sequencestream.model.SequenceData;
import com.onboarding.sequencestream.service.SequenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API controller for querying sequence data.
 * Provides endpoints to retrieve sequence information.
 */
@RestController
@RequestMapping("/api/sequences")
public class SequenceController {

    private final SequenceService sequenceService;

    public SequenceController(SequenceService sequenceService) {
        this.sequenceService = sequenceService;
    }

    /**
     * GET /api/sequences
     * Retrieves all sequence data.
     */
    @GetMapping
    public ResponseEntity<List<SequenceData>> getAllSequences() {
        List<SequenceData> sequences = sequenceService.getAllSequenceData();
        return ResponseEntity.ok(sequences);
    }

    /**
     * GET /api/sequences/{sequenceNumber}
     * Retrieves a specific sequence by its number.
     */
    @GetMapping("/{sequenceNumber}")
    public ResponseEntity<SequenceData> getSequenceByNumber(@PathVariable Long sequenceNumber) {
        return sequenceService.getSequenceData(sequenceNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/sequences/range?start={start}&end={end}
     * Retrieves sequences within a specified range.
     */
    @GetMapping("/range")
    public ResponseEntity<List<SequenceData>> getSequenceRange(
            @RequestParam Long start,
            @RequestParam Long end) {
        
        if (start > end) {
            return ResponseEntity.badRequest().build();
        }
        
        List<SequenceData> sequences = sequenceService.getSequenceDataInRange(start, end);
        return ResponseEntity.ok(sequences);
    }

    /**
     * GET /api/sequences/count
     * Returns the current sequence count.
     */
    @GetMapping("/count")
    public ResponseEntity<CountResponse> getSequenceCount() {
        long count = sequenceService.getCurrentSequenceCount();
        return ResponseEntity.ok(new CountResponse(count));
    }

    /**
     * Simple response wrapper for count endpoint.
     */
    private record CountResponse(long count) {}
}

