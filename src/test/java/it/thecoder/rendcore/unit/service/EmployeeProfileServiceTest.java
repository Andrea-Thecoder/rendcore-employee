package it.thecoder.rendcore.unit.service;


import io.ebean.ExpressionList;
import io.ebean.Transaction;
import it.thecoder.rendcore.employee.config.SecurityConfig;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.position.DetailemployeePositionDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.*;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeProfileRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.EmployeePosition;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import it.thecoder.rendcore.employee.service.EmployeeContractService;
import it.thecoder.rendcore.employee.service.EmployeeNumberGenerator;
import it.thecoder.rendcore.employee.service.EmployeePositionService;
import it.thecoder.rendcore.employee.service.EmployeeProfileService;
import jakarta.ws.rs.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeProfileServiceTest extends AbstractMockServiceTest<EmployeeProfile> {

    @Spy
    @InjectMocks
    private EmployeeProfileService employeeProfileService;

    @Mock
    private EmployeePositionService employeePositionService;

    @Mock
    private EmployeeContractService employeeContractService;

    @Mock
    private EmployeeNumberGenerator employeeNumberGenerator;

    @Mock
    private SecurityConfig  securityConfig;




    private static final UUID EMPLOYEE_ID = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        lenient().when(db.beginTransaction()).thenReturn(transaction);
    }


    @Test
    @Order(1)
    void createEmployeeProfileTest() {
        InsertEmployeeProfileDTO fakeDTO = mock(InsertEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);


        when(fakeDTO.toEntity()).thenReturn(fakeProfile);
        when(employeeNumberGenerator.generateEmployeeNumber()).thenReturn("EMP25ABC123");
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);

        doNothing().when(fakeProfile).setEmployeeNumber(anyString());

        doNothing().when(employeePositionService)
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));

        doNothing().when(employeeContractService)
                .createEmployeeContractNoTransaction(any(), eq(EMPLOYEE_ID), eq(transaction));

        UUID result = employeeProfileService.createEmployeeProfile(fakeDTO);

        assertEquals(EMPLOYEE_ID, result);

        verify(fakeProfile).insert(transaction);
        verify(employeePositionService)
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(employeeContractService)
                .createEmployeeContractNoTransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(2)
    void createEmployeeProfileInsertFailTest() {

        InsertEmployeeProfileDTO fakeDTO = mock(InsertEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        when(db.beginTransaction()).thenReturn(transaction);
        when(fakeDTO.toEntity()).thenReturn(fakeProfile);
        when(employeeNumberGenerator.generateEmployeeNumber()).thenReturn("EMP25ABC123");

        doThrow(RuntimeException.class)
                .when(fakeProfile)
                .insert(transaction);

        assertThrows(
                ServiceException.class,
                () -> employeeProfileService.createEmployeeProfile(fakeDTO)
        );

        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(3)
    void wrongCreateEmployeeProfileTestCaseECS() {
        InsertEmployeeProfileDTO fakeDTO = mock(InsertEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);


        when(fakeDTO.toEntity()).thenReturn(fakeProfile);
        when(employeeNumberGenerator.generateEmployeeNumber()).thenReturn("EMP25ABC123");
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);

        doNothing().when(fakeProfile).setEmployeeNumber(anyString());

        doNothing().when(employeePositionService)
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));

        doThrow(RuntimeException.class).when(employeeContractService)
                .createEmployeeContractNoTransaction(any(), eq(EMPLOYEE_ID), eq(transaction));

        assertThrows(ServiceException.class, () -> employeeProfileService.createEmployeeProfile(fakeDTO));

        verify(fakeProfile).insert(transaction);
        verify(employeePositionService)
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(4)
    void wrongCreateEmployeeProfileTestCaseEPS() {
        InsertEmployeeProfileDTO fakeDTO = mock(InsertEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);


        when(fakeDTO.toEntity()).thenReturn(fakeProfile);
        when(employeeNumberGenerator.generateEmployeeNumber()).thenReturn("EMP25ABC123");
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);

        doNothing().when(fakeProfile).setEmployeeNumber(anyString());

        doThrow(RuntimeException.class).when(employeePositionService)
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));

        assertThrows(ServiceException.class, () -> employeeProfileService.createEmployeeProfile(fakeDTO));


        verify(fakeProfile).insert(transaction);
        verify(employeePositionService)
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(employeeContractService, never())
                .createEmployeeContractNoTransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(5)
    void wrongCreateEmployeeProfileTestCaseENG() {
        InsertEmployeeProfileDTO fakeDTO = mock(InsertEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);


        when(fakeDTO.toEntity()).thenReturn(fakeProfile);
        when(employeeNumberGenerator.generateEmployeeNumber()).thenThrow(RuntimeException.class);
        assertThrows(ServiceException.class, () -> employeeProfileService.createEmployeeProfile(fakeDTO));


        verify(fakeProfile, never()).insert(transaction);
        verify(employeePositionService, never())
                .createEmployeePositionNotransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(employeeContractService, never())
                .createEmployeeContractNoTransaction(any(), eq(EMPLOYEE_ID), eq(transaction));
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(6)
    void findEmployeeProfileTest() {
        SearchEmployeeProfileRequest request = mock(SearchEmployeeProfileRequest.class);

        baseQuery(EmployeeProfile.class);
        when(expressionList.eq("archived", false)).thenReturn(expressionList);
        when(expressionList.findPagedList()).thenReturn(pagedList);

        PagedResultDTO<BaseDetailEmployeeProfileDTO> result = employeeProfileService.findEmployeeProfile(request);

        assertNotNull(result);
        verify(request).filterBuilder(expressionList);
        verify(request).pagination(any(ExpressionList.class), anyString());
        verify(expressionList).findPagedList();
    }

    @Test
    @Order(7)
    void getEmployeeProfileTest() {
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);
        EmployeePosition fakePosition = mock(EmployeePosition.class);

        DetailemployeePositionDTO fakeEPDto = mock(DetailemployeePositionDTO.class);
        DetailEmployeeContractDTO fakeECDto = mock(DetailEmployeeContractDTO.class);

        getQuery(fakeProfile);

        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        when(fakeProfile.getPosition()).thenReturn(fakePosition);
        when(fakePosition.getStatus()).thenReturn(EmployeeStatus.ACTIVE);

        when(employeePositionService.getEmployeePositionByEmployeeProfile(EMPLOYEE_ID))
                .thenReturn(fakeEPDto);

        when(employeeContractService.getLastEmployeeContractByEmployeeProfile(EMPLOYEE_ID))
                .thenReturn(fakeECDto);

        DetailEmployeeProfileDTO result =
                employeeProfileService.getEmployeeProfile(EMPLOYEE_ID);

        assertNotNull(result);
        assertEquals(EMPLOYEE_ID, result.getId());

        verify(employeePositionService)
                .getEmployeePositionByEmployeeProfile(EMPLOYEE_ID);

        verify(employeeContractService)
                .getLastEmployeeContractByEmployeeProfile(EMPLOYEE_ID);
    }

    @Test
    @Order(8)
    void getSummaryEmployeeProfile() {
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        getQuery(fakeProfile);
        SummaryEmployeeProfileDTO result = employeeProfileService.getSummaryEmployeeProfile(EMPLOYEE_ID);
        assertNotNull(result);
        assertEquals(EMPLOYEE_ID, result.getId());

    }

    @Test
    @Order(9)
    void getSummaryEmployeeProfileNotFoundTest() {
        getQuery(null);
        assertThrows(
                NotFoundException.class,
                () -> employeeProfileService.getSummaryEmployeeProfile(EMPLOYEE_ID)
        );
    }

    @Test
    @Order(10)
    void updateEmployeeProfileTest() {
        UpdateEmployeeProfileDTO fakeDTO = mock(UpdateEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        doNothing().when(fakeDTO).toUpdate(fakeProfile);
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        getQuery(fakeProfile);

        UUID result = employeeProfileService.updateEmployeeProfile(EMPLOYEE_ID, fakeDTO);
        assertNotNull(result);
        assertEquals(EMPLOYEE_ID, result);
        verify(transaction).commit();
        verify(transaction).close();
        verify(fakeProfile).save(transaction);
    }

    @Test
    @Order(11)
    void wrongUpdateEmployeeProfileTest() {
        UpdateEmployeeProfileDTO fakeDTO = mock(UpdateEmployeeProfileDTO.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        getQuery(fakeProfile);
        doNothing().when(fakeDTO).toUpdate(fakeProfile);
        doThrow(RuntimeException.class).when(fakeProfile).save(any(Transaction.class));

        assertThrows(ServiceException.class, () -> employeeProfileService.updateEmployeeProfile(EMPLOYEE_ID, fakeDTO));
    }

    @Test
    @Order(12)
    void softDeleteEmployeeProfileTest() {
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        getQuery(fakeProfile);
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        doNothing().when(employeePositionService)
                .softDeleteEmployeePosition(EMPLOYEE_ID, transaction);

        doNothing().when(employeeContractService)
                .terminateEmployeeContract(EMPLOYEE_ID, transaction);

        employeeProfileService.softDeleteEmployeeProfile(EMPLOYEE_ID);

        verify(fakeProfile).setArchived(true);
        verify(employeePositionService)
                .softDeleteEmployeePosition(EMPLOYEE_ID, transaction);
        verify(employeeContractService)
                .terminateEmployeeContract(EMPLOYEE_ID,transaction);
        verify(fakeProfile).save(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(13)
    void softDeleteEmployeeProfileTestFailCaseECS() {
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        getQuery(fakeProfile);
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        doNothing().when(employeePositionService)
                .softDeleteEmployeePosition(EMPLOYEE_ID, transaction);

        doThrow(RuntimeException.class).when(employeeContractService)
                .terminateEmployeeContract(EMPLOYEE_ID,transaction);

        assertThrows(ServiceException.class, () -> employeeProfileService.softDeleteEmployeeProfile(EMPLOYEE_ID));
        verify(employeePositionService)
                .softDeleteEmployeePosition(EMPLOYEE_ID, transaction);
        verify(fakeProfile, never()).save(transaction);
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(14)
    void softDeleteEmployeeProfileTestFailCaseEPS() {
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        getQuery(fakeProfile);
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        doThrow(RuntimeException.class).when(employeePositionService)
                .softDeleteEmployeePosition(eq(EMPLOYEE_ID), any(Transaction.class));

        assertThrows(ServiceException.class, () -> employeeProfileService.softDeleteEmployeeProfile(EMPLOYEE_ID));
        verify(fakeProfile, never()).save(transaction);
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(15)
    void deleteEmployeeProfileTest() {
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);
        getQuery(fakeProfile);
        when(fakeProfile.getId()).thenReturn(EMPLOYEE_ID);
        when(fakeProfile.getFiscalCode()).thenReturn("ABCD123ABCD123AB");
        when(securityConfig.hmacSecret()).thenReturn("ABCD123ABCDHASHED");


        doNothing().when(employeePositionService)
                .softDeleteEmployeePosition(EMPLOYEE_ID, transaction);

        doNothing().when(employeeContractService)
                .terminateEmployeeContract(EMPLOYEE_ID,transaction);

        employeeProfileService.deleteEmployeeProfile(EMPLOYEE_ID);

        String placeholderForDeleteProfile = "ANONYMIZED";
        String phonenumberForDeleteProfile = "000000000000000";
        verify(fakeProfile).setFirstname(placeholderForDeleteProfile);
        verify(fakeProfile).setLastname(placeholderForDeleteProfile);
        verify(fakeProfile).setEmail(placeholderForDeleteProfile);
        verify(fakeProfile).setPhoneNumber(phonenumberForDeleteProfile);
        verify(fakeProfile).setBirthDate(LocalDate.of(1900, 1, 1));
        verify(fakeProfile)
                .setBirthDate(LocalDate.of(1900, 1, 1));
        verify(fakeProfile).setFiscalCode(anyString());
        verify(fakeProfile).save(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }





    private void getQuery(EmployeeProfile fakeProfile) {
        Optional<EmployeeProfile> optional = fakeProfile == null ? Optional.empty() : Optional.of(fakeProfile);
        baseQuery(EmployeeProfile.class);
        when(expressionList.idEq(any(UUID.class))).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(optional);
    }


}
