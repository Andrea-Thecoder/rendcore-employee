package it.thecoder.rendcore.employee.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base32;
import org.apache.commons.lang3.StringUtils;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Utility class for cryptographic helper methods.
 */

@Slf4j
public final class SecurityUtils {

    private SecurityUtils() {}

    private static final String MAC_TYPE = "HmacSHA256";
    private static final Charset CHARSETS = StandardCharsets.UTF_8;

    /**
     * Computes an HMAC-SHA256 hash of the given input using the provided secret key.
     * <p>
     * The resulting hash is truncated to the first 10 bytes and encoded in Base32
     * without padding, returned as an uppercase string.
     *
     * @param secret the secret key used to initialize the HMAC algorithm
     * @param stringToHash  the input string to be hashed
     * @return a Base32-encoded, uppercase representation of the truncated hash
     * @throws IllegalArgumentException if the secret key is null or blank
     * @throws IllegalStateException    if a cryptographic error occurs during hashing
     */
    public static String hashSha256(String secret, String stringToHash) {
        try {
            if (StringUtils.isBlank(secret)) {
                log.error("hashSha256: Error while Hashing.  The secret key is blank! ");
                throw new IllegalArgumentException("Error while hashing: The secret key is blank! ");
            }
            Mac mac = Mac.getInstance(MAC_TYPE);
            mac.init(new SecretKeySpec(secret.getBytes(CHARSETS), MAC_TYPE));
            byte[] full = mac.doFinal(stringToHash.getBytes(CHARSETS));

            byte[] shortBytes = new byte[10];
            System.arraycopy(full, 0, shortBytes, 0, 10);

            Base32 base32 = new Base32();
            String b32 = base32.encodeAsString(shortBytes);

            return b32.replace("=", "").toUpperCase();

        } catch (Exception e) {
            log.error("hashSha256: Error while Hashing. Error message : {} ", e.getMessage());
            throw new IllegalStateException("Error while Hashing. Error : ", e);
        }
    }
}
