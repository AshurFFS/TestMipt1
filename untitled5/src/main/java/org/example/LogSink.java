package org.example;

@FunctionalInterface
public interface LogSink {
    void log(String message);
}