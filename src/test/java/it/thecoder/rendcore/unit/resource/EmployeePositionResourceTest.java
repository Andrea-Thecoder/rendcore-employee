package it.thecoder.rendcore.unit.resource;

import it.thecoder.rendcore.employee.api.EmployeePositionResource;
import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.employee.service.EmployeePositionService;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static it.thecoder.rendcore.unit.resource.TestConstants.MESSAGE_TEST_ERROR;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doNothing;

@ExtendWith(MockitoExtension.class)
 class EmployeePositionResourceTest {

    @InjectMocks
    private EmployeePositionResource employeePositionResource;

    @Mock
    EmployeePositionService employeePositionService;



    @Test
    @Order(1)
     void updateemployeePositionTest(){
        UUID id = UUID.randomUUID();
        String message = "Employee position updated";


        InsertEmployeePositionDTO dto = new  InsertEmployeePositionDTO();
        dto.setNote("note");

        doNothing().when(employeePositionService).updateEmployeePosition(id, dto);

        var result =  employeePositionResource.updateEmployeePosition(id, dto);

        assertNotNull(result);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);

    }
}
