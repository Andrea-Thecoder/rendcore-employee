package it.thecoder.rendcore.unit.service;

import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeContractRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.EmployeeContract;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.employee.service.EmployeeContractService;
import jakarta.ws.rs.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class EmployeeContractServiceTest extends AbstractMockServiceTest<EmployeeContract> {

    @Spy //utilizza il codice reale pur mantenendo il servizio mockato.
    @InjectMocks
    private EmployeeContractService employeeContractService;

    private UUID employeeId;

    @BeforeEach
    void setUp() {
        employeeId = UUID.randomUUID();
        lenient().when(db.beginTransaction()).thenReturn(transaction);
    }

    @Test
    @Order(1)
     void createEmployeeContractNoTransactionTest() {

        InsertEmployeeContractDTO insertDTO = mock(InsertEmployeeContractDTO.class);
        EmployeeContract fakeEC = mock(EmployeeContract.class);
        EmployeeProfile employeeProfile = mock(EmployeeProfile.class);

        when(insertDTO.toEntity()).thenReturn(fakeEC);
        when(db.reference(EmployeeProfile.class, employeeId))
                .thenReturn(employeeProfile);

        employeeContractService.createEmployeeContractNoTransaction(
                insertDTO,
                employeeId,
                transaction
        );

        verify(insertDTO).toEntity();
        verify(fakeEC).setEmployeeProfile(employeeProfile);
    }

    @Test
    @Order(2)
     void createEmployeeContractTest() {

        InsertEmployeeContractDTO insertDTO = mock(InsertEmployeeContractDTO.class);
        EmployeeContract fakeEC = mock(EmployeeContract.class);
        EmployeeProfile employeeProfile = mock(EmployeeProfile.class);
        UUID contractId = UUID.randomUUID();

        when(insertDTO.toEntity()).thenReturn(fakeEC);
        when(db.reference(EmployeeProfile.class, employeeId)).thenReturn(employeeProfile);
        when(fakeEC.getId()).thenReturn(contractId);
        when(fakeEC.getStartDate()).thenReturn(LocalDate.now());

        when(db.find(EmployeeContract.class)).thenReturn(query);
        when(query.setLabel(anyString())).thenReturn(query);
        when(query.where()).thenReturn(expressionList);
        when(expressionList.eq(anyString(), any(UUID.class))).thenReturn(expressionList);
        when(expressionList.isNull(anyString())).thenReturn(expressionList);
        when(expressionList.orderBy(anyString())).thenReturn(expressionList);
        when(expressionList.setMaxRows(anyInt())).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(Optional.empty());

        UUID id = employeeContractService.createEmployeeContract(employeeId, insertDTO);


        assertNotNull(id);
        assertEquals(id, contractId);
        verify(transaction, never()).rollback();
        verify(insertDTO).toEntity();
        verify(fakeEC).setEmployeeProfile(employeeProfile);
        verify(fakeEC).insert(transaction);
        verify(transaction).commit();
    }

    @Test
    @Order(3)
    void createWrongEmployeeContractTest() {

        InsertEmployeeContractDTO insertDTO = mock(InsertEmployeeContractDTO.class);
        EmployeeContract fakeEC = mock(EmployeeContract.class);

        when(insertDTO.toEntity()).thenReturn(fakeEC);
        when(db.reference(EmployeeProfile.class, employeeId))
                .thenReturn(mock(EmployeeProfile.class));

        doThrow(new RuntimeException("DB error"))
                .when(fakeEC).insert(transaction);

        assertThrows(ServiceException.class, () ->
                employeeContractService.createEmployeeContract(employeeId, insertDTO)
        );

        verify(transaction).close();
        verify(transaction, never()).commit();
    }

    @Test
    @Order(4)
    void deleteEmployeeContractTest() {

        UUID contractId = UUID.randomUUID();

        EmployeeContract fakeEC = mock(EmployeeContract.class);

        getQuery(fakeEC);

        employeeContractService.deleteEmployeeContract(contractId,employeeId);

        verify(transaction).commit();
        verify(transaction).close();
        verify(fakeEC).delete(transaction);
    }


    @Test
    @Order(4)
    void deleteWrongEmployeeContractTest() {

        UUID contractId = UUID.randomUUID();

        EmployeeContract fakeEC = mock(EmployeeContract.class);
        getQuery(fakeEC);

        doThrow(new RuntimeException("DB error")).when(fakeEC).delete(transaction);
        assertThrows(ServiceException.class, () -> employeeContractService.deleteEmployeeContract(contractId,employeeId));

        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(5)
    void deleteNotFoundEmployeeContractTest(){
        UUID contractId = UUID.randomUUID();
        getQuery(null);
        assertThrows(ServiceException.class, () -> employeeContractService.deleteEmployeeContract(contractId,employeeId));
        verify(transaction, never()).commit();
        verify(transaction).close();

    }

    @Test
    @Order(6)
    void findEmployeeContractTest(){

        SearchEmployeeContractRequest request = mock(SearchEmployeeContractRequest.class);

        when(db.find(EmployeeContract.class)).thenReturn(query);
        when(query.setLabel(anyString())).thenReturn(query);
        when(query.where()).thenReturn(expressionList);
        when(expressionList.eq(anyString(),any(UUID.class))).thenReturn(expressionList);
        when(expressionList.findPagedList()).thenReturn(pagedList);

        PagedResultDTO<DetailEmployeeContractDTO> result =
                employeeContractService.findEmployeeContractByEmployeeProfile(employeeId, request);

        assertNotNull(result);
        verify(request).filterBuilder(expressionList);
        verify(request).pagination(expressionList);
        verify(expressionList).findPagedList();
    }

    @Test
    @Order(7)
    void getLastEmployeecontractTest(){

        EmployeeContract fakeEC = mock(EmployeeContract.class);
        getLastQuery(fakeEC);

        DetailEmployeeContractDTO result = employeeContractService.getLastEmployeeContractByEmployeeProfile(employeeId);

        assertNotNull(result);
        assertEquals(fakeEC.getId(), result.getId());

    }

    @Test
    @Order(8)
    void getWrongLastEmployeeContractTest(){
        getLastQuery(null);

        assertThrows(NotFoundException.class, () -> employeeContractService.getLastEmployeeContractByEmployeeProfile(employeeId));
    }

    @Test
    @Order(9)
    void getEmployeeContractTest(){
        UUID contractId =  UUID.randomUUID();
        EmployeeContract fakeEC = mock(EmployeeContract.class);
        getQuery(fakeEC);

        DetailEmployeeContractDTO result = employeeContractService.getEmployeeContract(contractId,employeeId);

        assertNotNull(result);
        assertEquals(fakeEC.getId(), result.getId());

    }

    @Test
    @Order(9)
    void getWrongEmployeeContractTest(){
        UUID contractId =  UUID.randomUUID();
        getQuery(null);

        assertThrows(NotFoundException.class, () -> employeeContractService.getEmployeeContract(contractId,employeeId));
    }

    @Test
    @Order(10)
    void terminateEmployeeContractByIdTest(){
        EmployeeContract fakeEC = mock(EmployeeContract.class);
        getLastQuery(fakeEC);

        employeeContractService.terminateEmployeeContract(employeeId, transaction);

        verify(fakeEC).save(transaction);
        verify(fakeEC).setEndDate(any(LocalDate.class));
    }

    @Test
    @Order(11)
    void wrongTerminateEmployeeContractByIdTest(){
        getLastQuery(null);
        assertThrows(NotFoundException.class, () -> employeeContractService.terminateEmployeeContract(employeeId, transaction));
    }





    private void getQuery(EmployeeContract fakeEC){
        Optional<EmployeeContract> optional = fakeEC == null ?  Optional.empty() : Optional.of(fakeEC);
        when(db.find(EmployeeContract.class)).thenReturn(query);
        when(query.setLabel(anyString())).thenReturn(query);
        when(query.where()).thenReturn(expressionList);
        when(expressionList.idEq(any(UUID.class))).thenReturn(expressionList);
        when(expressionList.eq(anyString(), any(UUID.class))).thenReturn(expressionList);
        when(expressionList.setMaxRows(anyInt())).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(optional);
    }



    private void getLastQuery(EmployeeContract fakeEC){
        Optional<EmployeeContract> optional = fakeEC == null ?  Optional.empty() : Optional.of(fakeEC);
        when(db.find(EmployeeContract.class)).thenReturn(query);
        when(query.setLabel(anyString())).thenReturn(query);
        when(query.where()).thenReturn(expressionList);
        when(expressionList.eq(anyString(), any(UUID.class))).thenReturn(expressionList);
        when(expressionList.orderBy(anyString())).thenReturn(expressionList);
        when(expressionList.setMaxRows(anyInt())).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(optional);
    }


}

