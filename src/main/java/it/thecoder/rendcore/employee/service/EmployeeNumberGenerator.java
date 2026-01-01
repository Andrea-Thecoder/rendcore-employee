package it.thecoder.rendcore.employee.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;

import java.security.SecureRandom;
import java.time.LocalDate;

/**
 * Generates GDPR-compliant employee identification numbers.
 *
 * <p>Format: {@code EMP + YY + Base32(6)} — example: {@code EMP25A3K7R2}</p>
 *
 * <p>Characteristics:</p>
 * <ul>
 *     <li>Non-PII, pseudonymized identifier</li>
 *     <li>SecureRandom-based, collision-resistant (32⁶ ≈ 1 billion combinations)</li>
 *     <li>Uses a restricted Base32 alphabet without ambiguous characters</li>
 *     <li>Suitable for cross-service use (HR, Budget, Payroll, IT)</li>
 * </ul>
 *
 * <p>The generator validates uniqueness against the database and retries up to
 * {@code MAX_RETRY_ATTEMPTS} times before failing.</p>
 */
@ApplicationScoped
@Slf4j
public class EmployeeNumberGenerator {

    @Inject
    EmployeeProfileService employeeProfileService;

    private static final String BASE32_ALPHABET = "23456789ABCDEFGHJKMNPQRSTUVWXYZ";
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int MAX_RETRY_ATTEMPTS = 10;
    private static final String EMPLOYEE_NUMBER_PREFIX = "EMP";
    private static final int SECURE_RANDOM_LENGTH = 6;

    /**
     * Generates a unique employee number.
     *
     * @return a 10-character identifier (e.g., EMP25A3K7R2)
     * @throws IllegalStateException if uniqueness cannot be ensured after several attempts
     */
    public String generateEmployeeNumber() {
        String year = String.valueOf(LocalDate.now().getYear()).substring(2);

        for (int attempt = 0; attempt < MAX_RETRY_ATTEMPTS; attempt++) {
            String randomPart = generateSecureRandomString();
            String employeeNumber = EMPLOYEE_NUMBER_PREFIX + year + randomPart;

            if (!employeeProfileService.employeeNumberExistence(employeeNumber)) {
                return employeeNumber;
            }
        }

        throw new IllegalStateException(
                "Impossibile generare matricola univoca dopo " + MAX_RETRY_ATTEMPTS + " tentativi"
        );
    }

    /**
     * Validates the employee number format.
     *
     * @param employeeNumber the value to validate
     * @return true if the number matches the expected pattern
     */
    public boolean isValidFormat(String employeeNumber) {
        if (employeeNumber == null || employeeNumber.length() != 11) {
            return false;
        }

        return employeeNumber.matches("^EMP\\d{2}[" + BASE32_ALPHABET + "]{6}$");
    }


    /**
     * Computes statistics on ID-space usage to monitor potential collision risk.
     *
     * @return a record with assigned count, total combinations, and usage percentage
     */
    public CollisionStats getCollisionStatistics() {
        long totalEmployees = employeeProfileService.countEmployeeProfiles();

        long totalPossibleCombinations = (long) Math.pow(BASE32_ALPHABET.length(), 6);
        double usagePercentage = (totalEmployees * 100.0) / totalPossibleCombinations;

        return new CollisionStats(totalEmployees, totalPossibleCombinations, usagePercentage);
    }

    /**
     * Holds collision and usage metrics for the employee number space.
     */
    public record CollisionStats(
            long assignedEmployees,
            long totalCombinations,
            double usagePercentage
    ) {
        public boolean shouldAlert() {
            return usagePercentage > 80.0;
        }
    }

    /**
     * Generates a SecureRandom-based Base32 string using a non-ambiguous alphabet.
     *
     * @return a random 6-character Base32 string
     */
    private String generateSecureRandomString() {
        StringBuilder sb = new StringBuilder(SECURE_RANDOM_LENGTH);
        for (int i = 0; i < SECURE_RANDOM_LENGTH; i++) {
            int randomIndex = SECURE_RANDOM.nextInt(BASE32_ALPHABET.length());
            sb.append(BASE32_ALPHABET.charAt(randomIndex));
        }
        return sb.toString();
    }

}

