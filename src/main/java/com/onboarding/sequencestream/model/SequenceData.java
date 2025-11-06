package com.onboarding.sequencestream.model;

import java.time.LocalDateTime;

/**
 * Model representing a sequence number with associated random string.
 * This class is immutable to ensure thread-safety.
 */
public class SequenceData {
    private final Long sequenceNumber;
    private final String randomString;
    private final LocalDateTime timestamp;

    public SequenceData(Long sequenceNumber, String randomString) {
        this.sequenceNumber = sequenceNumber;
        this.randomString = randomString;
        this.timestamp = LocalDateTime.now();
    }

    public Long getSequenceNumber() {
        return sequenceNumber;
    }

    public String getRandomString() {
        return randomString;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "SequenceData{" +
                "sequenceNumber=" + sequenceNumber +
                ", randomString='" + randomString + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}

