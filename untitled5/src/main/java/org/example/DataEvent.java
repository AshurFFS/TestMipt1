package org.example;

import java.util.Objects;
import java.util.Optional;

public record DataEvent(
        DataOperation operation,
        String key,
        Optional<String> value
) {
    public DataEvent {
        Objects.requireNonNull(operation, "operation");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
    }
}