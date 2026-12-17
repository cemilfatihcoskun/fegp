package com.fatih.fegp.common.error;

import com.fatih.fegp.common.error.domain.DomainException;

import java.time.Instant;
import java.util.function.Supplier;

public class DomainGuard {
    private DomainGuard() {}

    public static void requireNonNull(Object value, Supplier<DomainException> exception) {
        if (value == null) {
            throw exception.get();
        }
    }

    public static void requireNonBlank(String value, Supplier<DomainException> exception) {
        if (value == null || value.isBlank()) {
            throw exception.get();
        }
    }

    public static void requireTrue(boolean condition, Supplier<DomainException> exception) {
        if (!condition) {
            throw exception.get();
        }
    }

    public static void requireLength(String value, int length, Supplier<DomainException> exception) {
        if (value == null || value.trim().length() != length) {
            throw exception.get();
        }
    }

    public static void requireNotAfter(Instant value, Instant max, Supplier<DomainException> exception) {
        if (value == null || value.isAfter(max)) {
            throw exception.get();
        }
    }

    public static void requireNotBefore(Instant value, Instant min, Supplier<DomainException> exception) {
        if (value == null || value.isBefore(min)) {
            throw exception.get();
        }
    }

    public static void requireBetween(Instant value, Instant min, Instant max, Supplier<DomainException> exception) {
        if (value == null || value.isBefore(min) || value.isAfter(max)) {
            throw exception.get();
        }
    }
}
