package com.onboarding.sequencestream.service;

import com.onboarding.sequencestream.model.SequenceData;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service layer for managing sequence data.
 * Uses thread-safe data structures for concurrent access.
 */
@Service
public class SequenceService {
    private final AtomicLong sequenceCounter = new AtomicLong(0);
    private final Map<Long, SequenceData> sequenceStore = new ConcurrentHashMap<>();
    private final Set<String> usedStrings = ConcurrentHashMap.newKeySet();
    private final Random random = new Random();

    /**
     * Generates the next sequence data with a unique random string.
     */
    public SequenceData generateNextSequence() {
        long sequenceNumber = sequenceCounter.incrementAndGet();
        String randomString = generateUniqueRandomString();
        
        SequenceData sequenceData = new SequenceData(sequenceNumber, randomString);
        sequenceStore.put(sequenceNumber, sequenceData);
        
        return sequenceData;
    }

    /**
     * Retrieves sequence data by sequence number.
     */
    public Optional<SequenceData> getSequenceData(Long sequenceNumber) {
        return Optional.ofNullable(sequenceStore.get(sequenceNumber));
    }

    /**
     * Retrieves all sequence data, sorted by sequence number.
     */
    public List<SequenceData> getAllSequenceData() {
        return sequenceStore.values().stream()
                .sorted(Comparator.comparing(SequenceData::getSequenceNumber))
                .toList();
    }

    /**
     * Retrieves sequence data within a range.
     */
    public List<SequenceData> getSequenceDataInRange(Long start, Long end) {
        return sequenceStore.values().stream()
                .filter(data -> data.getSequenceNumber() >= start && data.getSequenceNumber() <= end)
                .sorted(Comparator.comparing(SequenceData::getSequenceNumber))
                .toList();
    }

    /**
     * Gets the current sequence count.
     */
    public long getCurrentSequenceCount() {
        return sequenceCounter.get();
    }

    /**
     * Generates a unique random string that hasn't been used before.
     */
    private String generateUniqueRandomString() {
        String randomString;
        do {
            randomString = generateRandomString(10);
        } while (!usedStrings.add(randomString));
        
        return randomString;
    }

    /**
     * Generates a random alphanumeric string of specified length.
     */
    private String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }
        
        return sb.toString();
    }
}

