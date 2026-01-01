package it.thecoder.rendcore.unit.service;

import it.thecoder.rendcore.employee.service.EmployeeNumberGenerator;
import it.thecoder.rendcore.employee.service.EmployeeProfileService;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeNumberGeneratorTest {

    @Spy
    @InjectMocks
    private EmployeeNumberGenerator employeeNumberGenerator;

    @Mock
    private EmployeeProfileService employeeProfileService;

    @Test
    @Order(1)
    void generateEmployeeNumberTest() {
        when(employeeProfileService.employeeNumberExistence(anyString()))
                .thenReturn(false);

        String result = employeeNumberGenerator.generateEmployeeNumber();
        assertNotNull(result);
        assertTrue(employeeNumberGenerator.isValidFormat(result));
        verify(employeeProfileService, times(1))
                .employeeNumberExistence(result);
    }

    @Test
    @Order(2)
    void  generateEmployeeNumberTestFirstFailAfterSuccess() {
        when(employeeProfileService.employeeNumberExistence(anyString()))
                .thenReturn(true, true, false);

        String result = employeeNumberGenerator.generateEmployeeNumber();

        assertNotNull(result);
        assertTrue(employeeNumberGenerator.isValidFormat(result));
        verify(employeeProfileService, times(3))
                .employeeNumberExistence(anyString());
    }

    @Test
    @Order(3)
    void  wrongGenerateEmployeeNumberTest() {
        when(employeeProfileService.employeeNumberExistence(anyString()))
                .thenReturn(true);

        assertThrows(IllegalStateException.class, () -> employeeNumberGenerator.generateEmployeeNumber());
    }

    @Test
    @Order(4)
    void isValidFormatTest() {
        assertTrue(employeeNumberGenerator.isValidFormat("EMP25ABCDEF"));
    }

    @Test
    @Order(5)
    void isValidaFormatTestWrongNull(){
        assertFalse(employeeNumberGenerator.isValidFormat(null));
    }

    @Test
    @Order(6)
    void isValidaFormatTestWrongString() {
        assertFalse(employeeNumberGenerator.isValidFormat("EMP25O0I1AA"));
        assertFalse(employeeNumberGenerator.isValidFormat("EMP25ABC"));
    }

    @Test
    @Order(7)
    void getCollisionStatisticsTest() {
        when(employeeProfileService.countEmployeeProfiles())
                .thenReturn(1_000L);

        var stats = employeeNumberGenerator.getCollisionStatistics();

        assertEquals(1_000L, stats.assignedEmployees());
        assertTrue(stats.totalCombinations() > 0);
        assertTrue(stats.usagePercentage() >= 0);
    }

    @Test
    @Order(8)
    void collisionStatsWrong() {
        when(employeeProfileService.countEmployeeProfiles())
                .thenReturn(900_000_000L);

        var stats = employeeNumberGenerator.getCollisionStatistics();

        assertTrue(stats.shouldAlert());
    }

}
