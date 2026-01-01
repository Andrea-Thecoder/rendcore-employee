package it.thecoder.rendcore.unit.resource;


import it.thecoder.rendcore.employee.api.EmployeeContractResource;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeContractRequest;
import it.thecoder.rendcore.employee.service.EmployeeContractService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static it.thecoder.rendcore.unit.resource.TestConstants.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
@Slf4j
 class EmplyeeContractResourceTest {


    @Mock
    private EmployeeContractService employeeContractService;

    @InjectMocks
    private EmployeeContractResource employeeContractResource;



    @Test
    @Order(1)
     void findEmplyeeContractTest(){
        UUID  employeeId = UUID.randomUUID();
        SearchEmployeeContractRequest fakeRequest = new SearchEmployeeContractRequest();

        PagedResultDTO<DetailEmployeeContractDTO> fakeResult = PagedResultDTO.of(
                List.of(new DetailEmployeeContractDTO()),
                1,
                1,
                10
        );
        when(employeeContractService.findEmployeeContractByEmployeeProfile(employeeId,fakeRequest)).thenReturn(fakeResult);

        var result = employeeContractResource.findEmplyeeContract(employeeId,fakeRequest);

        assertNotNull(result);
        assertEquals(fakeResult,result,EQUALS_OBJECT_ERROR);
        verify(employeeContractService, times(1)).findEmployeeContractByEmployeeProfile(employeeId,fakeRequest);

    }

    @Test
    @Order(2)
     void getEmployeeContractTest(){
        UUID  employeeId = UUID.randomUUID();
        UUID id = UUID.randomUUID();

        DetailEmployeeContractDTO fakeResult = new DetailEmployeeContractDTO();
        fakeResult.setId(id);

        when(employeeContractService.getEmployeeContract(id, employeeId)).thenReturn(fakeResult);

        var result = employeeContractResource.getEmployeeContract(id,employeeId
        );

        assertNotNull(result);
        assertEquals(fakeResult,result,EQUALS_OBJECT_ERROR);
        assertEquals(id,result.getId(),ID_TEST_ERROR);
        verify(employeeContractService, times(1)).getEmployeeContract(id, employeeId);
    }


    @Test
    @Order(3)
     void createEmployeeContractTest(){
        UUID employeeId = UUID.randomUUID();
        UUID id = UUID.randomUUID();
        InsertEmployeeContractDTO fakeDTO = new InsertEmployeeContractDTO();
        String message = "Employee Contract created successfully";


        when(employeeContractService.createEmployeeContract(employeeId,fakeDTO)).thenReturn(id);

        var result = employeeContractResource.createEmployeeContract(employeeId,fakeDTO);

        assertNotNull(result);
        assertEquals(id,result.getPayload(),ID_TEST_ERROR);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(employeeContractService, times(1)).createEmployeeContract(employeeId,fakeDTO);
    }


    @Test
    @Order(4)
     void deleteEmployeeContractTest(){
        UUID employeeId = UUID.randomUUID();
        UUID id = UUID.randomUUID();
        String message = "Employee Contract deleted successfully";


        doNothing().when(employeeContractService).deleteEmployeeContract(id, employeeId);

        var result = employeeContractResource.deleteEmployeeContract(employeeId,id);

        assertNotNull(result);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(employeeContractService, times(1)).deleteEmployeeContract(id, employeeId);


    }









}
