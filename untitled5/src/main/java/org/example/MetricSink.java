package org.example;

@FunctionalInterface
public interface MetricSink {
    void record(String operation, long elapsedNanos);
}