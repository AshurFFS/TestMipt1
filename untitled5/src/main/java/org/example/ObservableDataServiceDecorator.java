package org.example;

import org.example.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ObservableDataServiceDecorator extends DataServiceDecorator {
    private final List<DataServiceListener> listeners = new ArrayList<>();

    public ObservableDataServiceDecorator(DataService delegate) {
        super(delegate);
    }

    public boolean addListener(DataServiceListener listener) {
        Objects.requireNonNull(listener, "listener");
        if (listeners.contains(listener)) {
            return false;
        }
        return listeners.add(listener);
    }

    public boolean removeListener(DataServiceListener listener) {
        Objects.requireNonNull(listener, "listener");
        return listeners.remove(listener);
    }

    @Override
    public void saveData(String key, String data) {
        delegate.saveData(key, data);
        publish(new DataEvent(DataOperation.SAVED, key, java.util.Optional.of(data)));
    }

    @Override
    public boolean deleteData(String key) {
        boolean deleted = delegate.deleteData(key);
        if (deleted) {
            publish(new DataEvent(DataOperation.DELETED, key, java.util.Optional.empty()));
        }
        return deleted;
    }

    private void publish(DataEvent event) {
        for (DataServiceListener listener : List.copyOf(listeners)) {
            listener.onDataChanged(event);
        }
    }
}