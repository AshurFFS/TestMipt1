package org.example;

public final class CachePolicies {
    private CachePolicies() {
    }

    /** Кэшировать найденные и пустые результаты. */
    public static CachePolicy allResults() {
        return (key, result) -> true;
    }

    /** Кэшировать только найденные значения. */
    public static CachePolicy presentResultsOnly() {
        return (key, result) -> result.isPresent();
    }
}