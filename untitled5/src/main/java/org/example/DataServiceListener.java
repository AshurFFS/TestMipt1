package org.example;

@FunctionalInterface
public interface DataServiceListener {
    void onDataChanged(DataEvent event);
}