package it.thecoder.rendcore.unit.resource;


import it.thecoder.rendcore.employee.api.EmployeeProfileResource;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.BaseDetailEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.DetailEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.InsertEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.UpdateEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeProfileRequest;
import it.thecoder.rendcore.employee.service.EmployeeProfileService;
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
 class EmployeeProfileResourceTest {

    @Mock
    private EmployeeProfileService employeeProfileService;

    @InjectMocks
    private EmployeeProfileResource  employeeProfileResource;


    @Test
    @Order(1)
     void findEmployeeProfileTest(){

        /*ARRANGE PHASE*/
        //crea dei fake inputparams che accetta l'endpoint.
        SearchEmployeeProfileRequest request = new SearchEmployeeProfileRequest();

        //crea la fake output dell'endpoint.
        PagedResultDTO<BaseDetailEmployeeProfileDTO>  fakeResult =   PagedResultDTO.of(
                List.of(new BaseDetailEmployeeProfileDTO() ),
                1,1,10);


        //mock per simulazione output.
        when(employeeProfileService.findEmployeeProfile(request)).thenReturn(fakeResult);

        /*ACT PHASE*/

        //richiamo il method della risorsa.
        var result =  employeeProfileResource.findEmployeeProfile(request);

        /*ASSERT PHASE*/

        assertNotNull(result);
        assertEquals(fakeResult,result,EQUALS_OBJECT_ERROR);
        verify(employeeProfileService, times(1)).findEmployeeProfile(request);

    }

    @Test
    @Order(2)
     void findEmployeeProfileByIdTest(){

        UUID id = UUID.randomUUID();

        DetailEmployeeProfileDTO fakeResult =    new DetailEmployeeProfileDTO();
        fakeResult.setId(id);

        when(employeeProfileService.getEmployeeProfile(id)).thenReturn(fakeResult);

        var result = employeeProfileResource.getEmployeeProfile(id);

        assertNotNull(result);
        assertEquals(fakeResult,result,EQUALS_OBJECT_ERROR);
        assertEquals(id,result.getId(),ID_TEST_ERROR);
        verify(employeeProfileService, times(1)).getEmployeeProfile(id);
    }

    @Test
    @Order(3)
     void createEmployeeProfileTest(){

        UUID id = UUID.randomUUID();
        String message = "Employee Profile created successfully";

        InsertEmployeeProfileDTO dto = new InsertEmployeeProfileDTO();
        dto.setFirstname("Firstname");
        dto.setLastname("Lastname");

        when(employeeProfileService.createEmployeeProfile(dto)).thenReturn(id);

        var result =  employeeProfileResource.createEmployeeProfile(dto);

        assertNotNull(result);
        assertEquals(id,result.getPayload(),ID_TEST_ERROR);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(employeeProfileService, times(1)).createEmployeeProfile(dto);

    }

    @Test
    @Order(4)
     void updateEmployeeProfileTest(){
        UUID id = UUID.randomUUID();
        String message = "Employee Profile updated successfully";

        UpdateEmployeeProfileDTO dto = new UpdateEmployeeProfileDTO();
        dto.setPhoneNumber("00000000000");

        when(employeeProfileService.updateEmployeeProfile(id,dto)).thenReturn(id);

        var result = employeeProfileResource.updateEmployeeProfile(id,dto);

        assertNotNull(result);
        assertEquals(id,result.getPayload(),ID_TEST_ERROR);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(employeeProfileService, times(1)).updateEmployeeProfile(id,dto);

    }

    @Test
    @Order(5)
     void archiveEmployeeProfileTest(){
        UUID id = UUID.randomUUID();
        String message = "Employee Profile archived successfully.";

        doNothing().when(employeeProfileService).softDeleteEmployeeProfile(id);

        var result =employeeProfileResource.archiveEmployeeProfile(id);

        assertNotNull(result);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(employeeProfileService, times(1)).softDeleteEmployeeProfile(id);
    }

    @Test
    @Order(6)
     void deleteEmployeeProfileTest(){
        UUID id = UUID.randomUUID();
        String message = "Employee Profile deleted successfully.";

        doNothing().when(employeeProfileService).deleteEmployeeProfile(id);

        var result =employeeProfileResource.deleteEmployeeProfile(id);
        assertNotNull(result);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(employeeProfileService, times(1)).deleteEmployeeProfile(id);

    }


}
