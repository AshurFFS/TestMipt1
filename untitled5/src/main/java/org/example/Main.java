package org.example;

import org.example.*;

public final class Main {
    public static void main(String[] args) {
        DataService storage = new InMemoryDataService();
        DataService cached = new CachingDataServiceDecorator(
                storage, CachePolicies.presentResultsOnly());
        ObservableDataServiceDecorator observable = new ObservableDataServiceDecorator(cached);
        observable.addListener(e -> System.out.println("event " + e));

        DataService service = new ValidationDataServiceDecorator(
                new LoggingDataServiceDecorator(
                        new MetricsDataServiceDecorator(
                                observable,
                                System::nanoTime,
                                (op, ns) -> System.out.println("metric " + op + " " + ns)),
                        System.out::println));

        service.saveData("k", "v");
        System.out.println(service.findDataByKey("k"));
        service.deleteData("k");
        System.out.println(service.findDataByKey("k"));
    }
}