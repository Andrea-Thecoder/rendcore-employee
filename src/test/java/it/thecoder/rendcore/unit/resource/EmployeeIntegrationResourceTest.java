package it.thecoder.rendcore.unit.resource;


import it.thecoder.rendcore.employee.api.EmployeeIntegrationResource;
import it.thecoder.rendcore.employee.dto.employee.profile.SummaryEmployeeProfileDTO;
import it.thecoder.rendcore.employee.service.EmployeeProfileService;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static it.thecoder.rendcore.unit.resource.TestConstants.EQUALS_OBJECT_ERROR;
import static it.thecoder.rendcore.unit.resource.TestConstants.ID_TEST_ERROR;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
 class EmployeeIntegrationResourceTest {

    @Mock
    EmployeeProfileService employeeProfileService;

    @InjectMocks
    EmployeeIntegrationResource  employeeIntegrationResource;



    @Test
    @Order(1)
     void getEmployeeProfileByIdTest(){
        UUID id = UUID.randomUUID();

        SummaryEmployeeProfileDTO fakeResult =    new SummaryEmployeeProfileDTO();
        fakeResult.setId(id);

        when(employeeProfileService.getSummaryEmployeeProfile(id)).thenReturn(fakeResult);

        var result = employeeIntegrationResource.getEmployeeProfileById(id);

        assertNotNull(result);
        assertEquals(fakeResult,result,EQUALS_OBJECT_ERROR);
        assertEquals(id,result.getId(),ID_TEST_ERROR);
        verify(employeeProfileService, times(1)).getSummaryEmployeeProfile(id);


    }
}
