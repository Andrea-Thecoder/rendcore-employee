package it.thecoder.rendcore.unit.service;


import it.thecoder.rendcore.employee.dto.employee.position.DetailemployeePositionDTO;
import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.EmployeePosition;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import it.thecoder.rendcore.employee.service.EmployeePositionService;
import jakarta.ws.rs.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeePositionServiceTest extends AbstractMockServiceTest<EmployeePosition> {

    @Spy
    @InjectMocks
    private EmployeePositionService employeePositionService;


    private static final UUID EMPLOYEE_ID = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        lenient().when(db.beginTransaction()).thenReturn(transaction);
    }


    @Test
    @Order(1)
    void createEmployeePositionNotransactionTest() {
        InsertEmployeePositionDTO fakeDTO = mock(InsertEmployeePositionDTO.class);
        EmployeePosition fakeEP = mock(EmployeePosition.class);
        EmployeeProfile fakeProfile = mock(EmployeeProfile.class);

        when(fakeDTO.toEntity()).thenReturn(fakeEP);

        when(db.reference(EmployeeProfile.class, EMPLOYEE_ID))
                .thenReturn(fakeProfile);
        employeePositionService.createEmployeePositionNotransaction(fakeDTO, EMPLOYEE_ID, transaction);
        verify(fakeEP).insert(transaction);
        verify(fakeEP).setEmployeeProfile(any(EmployeeProfile.class));

    }

    @Test
    @Order(2)
    void wrongCreateEmployeePositionNotransactionTest() {
        InsertEmployeePositionDTO fakeDTO = mock(InsertEmployeePositionDTO.class);
        EmployeePosition fakeEP = mock(EmployeePosition.class);

        when(fakeDTO.toEntity()).thenReturn(fakeEP);
        when(db.reference(EmployeeProfile.class, EMPLOYEE_ID))
                .thenThrow(new RuntimeException("DB error"));
        assertThrows(ServiceException.class,
                () -> employeePositionService.createEmployeePositionNotransaction(
                        fakeDTO, EMPLOYEE_ID, transaction));

        verify(fakeEP, never()).insert(any());
    }


    @Test
    @Order(3)
    void getEmployeePositionByEmployeeProfileTest(){
        EmployeePosition fakeEP = mock(EmployeePosition.class);
        getQuery(fakeEP);

        DetailemployeePositionDTO result = employeePositionService.getEmployeePositionByEmployeeProfile(EMPLOYEE_ID);

        assertNotNull(result);
        assertEquals(fakeEP.getId(), result.getid());
    }

    @Test
    @Order(4)
    void getWrongEmployeePositionByEmployeeProfileTest(){
        getQuery(null);

       assertThrows(NotFoundException.class,()-> employeePositionService.getEmployeePositionByEmployeeProfile(EMPLOYEE_ID));
    }

    @Test
    @Order(5)
    void softDeleteEmployeePositionTest(){
        EmployeePosition fakeEP = mock(EmployeePosition.class);
        getQuery(fakeEP);

        employeePositionService.softDeleteEmployeePosition(EMPLOYEE_ID, transaction);

        verify(fakeEP).setStatus(EmployeeStatus.TERMINATED);
        verify(fakeEP).update(transaction);

    }

    @Test
    @Order(6)
    void updateEmployeePositionTest(){
        EmployeePosition fakeEP = mock(EmployeePosition.class);
        InsertEmployeePositionDTO fakeDTO = mock(InsertEmployeePositionDTO.class);
        getQuery(fakeEP);

        when(fakeDTO.toUpdate(fakeEP)).thenReturn(fakeEP);


        employeePositionService.updateEmployeePosition(EMPLOYEE_ID,fakeDTO);

        verify(fakeEP).update(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(7)
    void wrongUpdateEmployeePositionTest(){

        EmployeePosition fakeEP = mock(EmployeePosition.class);
        InsertEmployeePositionDTO fakeDTO = mock(InsertEmployeePositionDTO.class);


        getQuery(fakeEP);

        when(fakeDTO.toUpdate(fakeEP)).thenReturn(fakeEP);

        doThrow(RuntimeException.class)
                .when(fakeEP)
                .update(any());

        assertThrows(
                ServiceException.class,
                () -> employeePositionService.updateEmployeePosition(EMPLOYEE_ID, fakeDTO)
        );

        verify(fakeEP).update(transaction);
        verify(transaction, never()).commit();
        verify(transaction).close();
    }





    private void getQuery(EmployeePosition fakeEP){
        Optional<EmployeePosition> option = fakeEP == null ? Optional.empty() : Optional.of(fakeEP);
        baseQuery(EmployeePosition.class);
        when(expressionList.eq(anyString(),any(UUID.class))).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(option);
    }


}
