package com.samhcoco.spring.grpc.springgrpc.util;

import com.google.protobuf.Timestamp;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.time.Instant;
import java.util.Objects;

/**
 * Utility class for calculations and operations involving Date types.
 */
public abstract class DateUtil {
    /**
     * Returns the number of years between the given start and end timestamps.
     * @param start {@link Timestamp}.
     * @param end {@link Timestamp}
     * @return Years between start and end.
     */
    public static double yearsBetween(@NonNull Timestamp start, @Nullable Timestamp end) {
        Objects.requireNonNull(start, "'start' timestamp cannot be null.");

        Instant startInstant = Instant.ofEpochSecond(start.getSeconds(), start.getNanos());
        Instant endInstant = (end == null) ? Instant.now() : Instant.ofEpochSecond(end.getSeconds(), end.getNanos());

        long secondsBetween = endInstant.getEpochSecond() - startInstant.getEpochSecond();
        return secondsBetween / (365.25 * 24 * 60 * 60.0);
    }
}
