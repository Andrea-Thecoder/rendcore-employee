package it.thecoder.rendcore.employee.utils;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;


/**
 * Utility class for Generic helper methods.
 */

@ApplicationScoped
@Slf4j
public final class GenericUtils {

    private GenericUtils() {}

    /**
     * Returns {@code true} if the given {@link BigDecimal} is not {@code null}
     * and its numeric value is not zero.
     * <p>
     * The comparison uses {@link BigDecimal#compareTo(BigDecimal)} to ignore scale differences.
     *
     * @param number the {@link BigDecimal} to check, may be {@code null}
     * @return {@code true} if {@code number} is non-null and not zero; {@code false} otherwise
     */
    public static boolean isNotNullOrZero(BigDecimal number) {
        return number != null && number.compareTo(BigDecimal.ZERO) != 0;
    }


    public static LocalDateTime localDateTimeFromOffsetDateTime(OffsetDateTime time) {
        if (time == null) {
            return null;
        }
        return time.atZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
    }

}
